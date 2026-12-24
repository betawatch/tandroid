// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.LinearLayout;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class nw0 extends WebChromeClient {
    public de a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ qw0 e;

    public nw0(qw0 qw0Var, Context context, boolean z, long j) {
        this.e = qw0Var;
        this.b = context;
        this.c = z;
        this.d = j;
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
    }

    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        yv0 yv0Var;
        qw0 qw0Var = this.e;
        qw0Var.b("onCloseWindow " + webView);
        vw0 vw0Var = qw0Var.R;
        if (vw0Var == null || (yv0Var = vw0Var.c) == null) {
            Runnable runnable = qw0Var.V;
            if (runnable != null) {
                runnable.run();
                qw0Var.V = null;
            }
        } else {
            yv0Var.z();
        }
        super.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e T;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        qw0 qw0Var = this.e;
        qw0Var.b(str);
        String url = qw0Var.getUrl();
        if (!pk7.u1(znc.t0).T2()) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebViewClient(new mw0(this, webView2));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
        if (qw0Var.R == null || (T = LaunchActivity.T()) == null) {
            return false;
        }
        if (T.getParentLayout() instanceof ActionBarLayout) {
            T = ((ActionBarLayout) T.getParentLayout()).getSheetFragment();
        }
        o createArticleViewer = T.createArticleViewer(true);
        if (createArticleViewer.v0 != null) {
            int i = 0;
            while (true) {
                m[] mVarArr = createArticleViewer.v0;
                if (i >= mVarArr.length) {
                    break;
                }
                m mVar = mVarArr[i];
                if (mVar != null) {
                    mVar.f.setOpener(qw0Var);
                }
                i++;
            }
        }
        qw0 qw0Var2 = null;
        createArticleViewer.L(null, null, null, null);
        m mVar2 = createArticleViewer.v0[0];
        if (mVar2 != null && mVar2.e()) {
            if (createArticleViewer.v0[0].getWebView() == null) {
                createArticleViewer.v0[0].f.a();
            }
            qw0Var2 = createArticleViewer.v0[0].getWebView();
        }
        if (!TextUtils.isEmpty(url)) {
            qw0Var2.E = url;
        }
        qw0Var.b("onCreateWindow: newWebView=" + qw0Var2);
        if (qw0Var2 == null) {
            createArticleViewer.l(true, true);
            return false;
        }
        ((WebView.WebViewTransport) message.obj).setWebView(qw0Var2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        de deVar = this.a;
        qw0 qw0Var = this.e;
        if (deVar == null) {
            qw0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
            return;
        }
        qw0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        qw0 qw0Var = this.e;
        vw0 vw0Var = qw0Var.R;
        byte b = 0;
        if (vw0Var == null || vw0Var.a0 == null) {
            qw0Var.b("onGeolocationPermissionsShowPrompt: no container");
            callback.invoke(str, false, false);
            return;
        }
        qw0Var.b("onGeolocationPermissionsShowPrompt " + str);
        boolean z = this.c;
        String r = z ? moc.r(qw0Var.R.V) : bm.L0(qw0Var.getUrl(), false);
        vw0 vw0Var2 = qw0Var.R;
        de W = dk.W(vw0Var2.a0, vw0Var2.e, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, R.raw.permission_request_location, wi6.a0(null, null, z ? 2131752878 : 2131742280, r), wi6.a0(null, null, z ? 2131752877 : 2131742279, r), new hw0(this, callback, str, b));
        this.a = W;
        W.show();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        boolean[] zArr = {false};
        vw0 vw0Var = this.e.R;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vw0Var == null ? null : vw0Var.e, this.b);
        String k = this.c ? qi3.k(znc.t0, this.d) : wi6.a0(null, null, 2131742276, str);
        de deVar = alertDialog$Builder.a;
        deVar.S = k;
        deVar.U = str2;
        alertDialog$Builder.j(wi6.M0(2131747424, null), new jw0(zArr, jsResult, (byte) 2));
        deVar.setOnDismissListener(new kw0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        byte b = 1;
        byte b2 = 0;
        boolean[] zArr = {false};
        vw0 vw0Var = this.e.R;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vw0Var == null ? null : vw0Var.e, this.b);
        String k = this.c ? qi3.k(znc.t0, this.d) : wi6.a0(null, null, 2131742276, str);
        de deVar = alertDialog$Builder.a;
        deVar.S = k;
        deVar.U = str2;
        alertDialog$Builder.g(wi6.M0(2131752564, null), new jw0(zArr, jsResult, b2));
        alertDialog$Builder.j(wi6.M0(2131747424, null), new jw0(zArr, jsResult, b));
        deVar.setOnDismissListener(new kw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        vw0 vw0Var = this.e.R;
        k0c k0cVar = vw0Var == null ? null : vw0Var.e;
        byte b = 0;
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        String k = this.c ? qi3.k(znc.t0, this.d) : wi6.a0(null, null, 2131742276, str);
        de deVar = alertDialog$Builder.a;
        deVar.S = k;
        deVar.U = str2;
        zw3 zw3Var = new zw3(context, k0cVar);
        zw3Var.s0 = true;
        zw3Var.setTextSize(1, 18.0f);
        r1c.X(zw3Var, p0c.d5, k0cVar);
        r1c.l(zw3Var, 34, p0c.Gi, k0cVar);
        zw3Var.setFocusable(true);
        zw3Var.setInputType(147457);
        r1c.F(zw3Var, p0c.e6, p0c.f6, p0c.j7, k0cVar);
        zw3Var.setImeOptions(6);
        zw3Var.setBackgroundDrawable(null);
        zw3Var.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        zw3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(zw3Var, o6f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        deVar.a = bm.M(292.0f);
        alertDialog$Builder.g(wi6.M0(2131752564, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(wi6.M0(2131747424, null), new cf(zArr, (Object) jsPromptResult, (Object) zw3Var, (byte) 6));
        alertDialog$Builder.i(new bg(zArr, jsPromptResult, (byte) 8));
        deVar.P = new iw0(zw3Var, b);
        zw3Var.setOnEditorActionListener(new lw0(zArr, jsPromptResult, zw3Var, alertDialog$Builder.o()));
        bm.g3(new ys0(zw3Var, (byte) 3));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        de deVar = this.a;
        if (deVar != null) {
            deVar.dismiss();
            this.a = null;
        }
        qw0 qw0Var = this.e;
        if (qw0Var.R == null) {
            qw0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        qw0Var.b("onPermissionRequest " + permissionRequest);
        byte b = 0;
        boolean z = this.c;
        String r = z ? moc.r(qw0Var.R.V) : bm.L0(qw0Var.getUrl(), false);
        String[] resources = permissionRequest.getResources();
        byte b2 = 1;
        if (resources.length != 1) {
            if (resources.length == 2) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                    if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                        vw0 vw0Var = qw0Var.R;
                        de W = dk.W(vw0Var.a0, vw0Var.e, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, R.raw.permission_request_camera, wi6.a0(null, null, z ? 2131752883 : 2131742284, r), wi6.a0(null, null, z ? 2131752882 : 2131742283, r), new gw0(this, permissionRequest, resources, b));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        String str = resources[0];
        vw0 vw0Var2 = qw0Var.R;
        if (vw0Var2.a0 == null) {
            permissionRequest.deny();
            return;
        }
        if (vw0Var2.Q0 != null) {
            permissionRequest.grant(resources);
            return;
        }
        str.getClass();
        if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
            vw0 vw0Var3 = qw0Var.R;
            de W2 = dk.W(vw0Var3.a0, vw0Var3.e, new String[]{"android.permission.CAMERA"}, R.raw.permission_request_camera, wi6.a0(null, null, z ? 2131752881 : 2131742282, r), wi6.a0(null, null, z ? 2131752880 : 2131742281, r), new fw0(this, permissionRequest, str, b2));
            this.a = W2;
            W2.show();
            return;
        }
        if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
            vw0 vw0Var4 = qw0Var.R;
            de W3 = dk.W(vw0Var4.a0, vw0Var4.e, new String[]{"android.permission.RECORD_AUDIO"}, R.raw.permission_request_microphone, wi6.a0(null, null, z ? 2131752876 : 2131742278, r), wi6.a0(null, null, z ? 2131752875 : 2131742277, r), new fw0(this, permissionRequest, str, b));
            this.a = W3;
            W3.show();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        de deVar = this.a;
        qw0 qw0Var = this.e;
        if (deVar == null) {
            qw0Var.b("onPermissionRequestCanceled: no dialog");
            return;
        }
        qw0Var.b("onPermissionRequestCanceled: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        qw0 qw0Var = this.e;
        vw0 vw0Var = qw0Var.R;
        if (vw0Var == null || vw0Var.x == null) {
            qw0Var.b("onProgressChanged " + i + "%: no container");
            return;
        }
        qw0Var.b("onProgressChanged " + i + "%");
        qw0Var.R.x.accept(Float.valueOf(((float) i) / 100.0f));
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        qw0 qw0Var = this.e;
        HashMap hashMap = qw0Var.Q;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        qw0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(qw0Var.getUrl(), qw0Var.M) || qw0Var.P == null || bitmap.getWidth() > qw0Var.P.getWidth())) {
            qw0Var.P = bitmap;
            qw0Var.M = qw0Var.getUrl();
            qw0Var.N = true;
            qw0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(qw0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(qw0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        qw0 qw0Var = this.e;
        qw0Var.b("onReceivedTitle title=" + str);
        if (!qw0Var.h) {
            qw0Var.K = true;
            qw0Var.L = str;
        }
        vw0 vw0Var = qw0Var.R;
        if (vw0Var != null) {
            vw0Var.F();
        }
        super.onReceivedTitle(webView, str);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        this.e.b("onReceivedTouchIconUrl url=" + str + " precomposed=" + z);
        super.onReceivedTouchIconUrl(webView, str, z);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        qw0 qw0Var = this.e;
        Activity X = bm.X(qw0Var.getContext());
        if (X == null) {
            qw0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        vw0 vw0Var = qw0Var.R;
        if (vw0Var == null) {
            qw0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = vw0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        qw0Var.R.y = valueCallback;
        boolean z = fileChooserParams.getMode() == 1;
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        qw0Var.b("onShowFileChooser: true");
        return true;
    }
}
