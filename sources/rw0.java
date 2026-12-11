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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class rw0 extends WebChromeClient {
    public ce a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ uw0 e;

    public rw0(uw0 uw0Var, Context context, boolean z, long j) {
        this.e = uw0Var;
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
        cw0 cw0Var;
        uw0 uw0Var = this.e;
        uw0Var.b("onCloseWindow " + webView);
        zw0 zw0Var = uw0Var.R;
        if (zw0Var == null || (cw0Var = zw0Var.c) == null) {
            Runnable runnable = uw0Var.V;
            if (runnable != null) {
                runnable.run();
                uw0Var.V = null;
            }
        } else {
            cw0Var.z();
        }
        super.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        uw0 uw0Var = this.e;
        uw0Var.b(str);
        String url = uw0Var.getUrl();
        if (!li7.s1(djc.t0).S2()) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebViewClient(new qw0(this, webView2));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
        if (uw0Var.R == null || (S = LaunchActivity.S()) == null) {
            return false;
        }
        if (S.getParentLayout() instanceof ActionBarLayout) {
            S = ((ActionBarLayout) S.getParentLayout()).getSheetFragment();
        }
        o createArticleViewer = S.createArticleViewer(true);
        if (createArticleViewer.v0 != null) {
            int i = 0;
            while (true) {
                m[] mVarArr = createArticleViewer.v0;
                if (i >= mVarArr.length) {
                    break;
                }
                m mVar = mVarArr[i];
                if (mVar != null) {
                    mVar.f.setOpener(uw0Var);
                }
                i++;
            }
        }
        uw0 uw0Var2 = null;
        createArticleViewer.L(null, null, null, null);
        m mVar2 = createArticleViewer.v0[0];
        if (mVar2 != null && mVar2.e()) {
            if (createArticleViewer.v0[0].getWebView() == null) {
                createArticleViewer.v0[0].f.a();
            }
            uw0Var2 = createArticleViewer.v0[0].getWebView();
        }
        if (!TextUtils.isEmpty(url)) {
            uw0Var2.E = url;
        }
        uw0Var.b("onCreateWindow: newWebView=" + uw0Var2);
        if (uw0Var2 == null) {
            createArticleViewer.l(true, true);
            return false;
        }
        ((WebView.WebViewTransport) message.obj).setWebView(uw0Var2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        ce ceVar = this.a;
        uw0 uw0Var = this.e;
        if (ceVar == null) {
            uw0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
            return;
        }
        uw0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        uw0 uw0Var = this.e;
        zw0 zw0Var = uw0Var.R;
        byte b = 0;
        if (zw0Var == null || zw0Var.a0 == null) {
            uw0Var.b("onGeolocationPermissionsShowPrompt: no container");
            callback.invoke(str, false, false);
            return;
        }
        uw0Var.b("onGeolocationPermissionsShowPrompt " + str);
        boolean z = this.c;
        String r = z ? rjc.r(uw0Var.R.V) : am.K0(uw0Var.getUrl(), false);
        zw0 zw0Var2 = uw0Var.R;
        ce W = ck.W(zw0Var2.a0, zw0Var2.e, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, R.raw.permission_request_location, jh6.a0(null, null, z ? 2131752878 : 2131742383, r), jh6.a0(null, null, z ? 2131752877 : 2131742382, r), new lw0(this, callback, str, b));
        this.a = W;
        W.show();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        boolean[] zArr = {false};
        zw0 zw0Var = this.e.R;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw0Var == null ? null : zw0Var.e, this.b);
        String k = this.c ? fi3.k(djc.t0, this.d) : jh6.a0(null, null, 2131742379, str);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = k;
        ceVar.U = str2;
        alertDialog$Builder.j(jh6.M0(2131747489, null), new nw0(zArr, jsResult, (byte) 2));
        ceVar.setOnDismissListener(new ow0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        byte b = 1;
        byte b2 = 0;
        boolean[] zArr = {false};
        zw0 zw0Var = this.e.R;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw0Var == null ? null : zw0Var.e, this.b);
        String k = this.c ? fi3.k(djc.t0, this.d) : jh6.a0(null, null, 2131742379, str);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = k;
        ceVar.U = str2;
        alertDialog$Builder.g(jh6.M0(2131752564, null), new nw0(zArr, jsResult, b2));
        alertDialog$Builder.j(jh6.M0(2131747489, null), new nw0(zArr, jsResult, b));
        ceVar.setOnDismissListener(new ow0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        zw0 zw0Var = this.e.R;
        ewb ewbVar = zw0Var == null ? null : zw0Var.e;
        byte b = 0;
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String k = this.c ? fi3.k(djc.t0, this.d) : jh6.a0(null, null, 2131742379, str);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = k;
        ceVar.U = str2;
        hw3 hw3Var = new hw3(context, ewbVar);
        hw3Var.s0 = true;
        hw3Var.setTextSize(1, 18.0f);
        hxb.X(hw3Var, jwb.j5, ewbVar);
        hxb.l(hw3Var, 34, jwb.Mi, ewbVar);
        hw3Var.setFocusable(true);
        hw3Var.setInputType(147457);
        hxb.F(hw3Var, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        hw3Var.setImeOptions(6);
        hw3Var.setBackgroundDrawable(null);
        hw3Var.setPadding(0, am.M(6.0f), 0, am.M(6.0f));
        hw3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(hw3Var, b1f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        ceVar.a = am.M(292.0f);
        alertDialog$Builder.g(jh6.M0(2131752564, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(jh6.M0(2131747489, null), new bf(zArr, (Object) jsPromptResult, (Object) hw3Var, (byte) 6));
        alertDialog$Builder.i(new ag(zArr, jsPromptResult, (byte) 8));
        ceVar.P = new mw0(hw3Var, b);
        hw3Var.setOnEditorActionListener(new pw0(zArr, jsPromptResult, hw3Var, alertDialog$Builder.o()));
        am.f3(new ct0(hw3Var, (byte) 3));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        ce ceVar = this.a;
        if (ceVar != null) {
            ceVar.dismiss();
            this.a = null;
        }
        uw0 uw0Var = this.e;
        if (uw0Var.R == null) {
            uw0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        uw0Var.b("onPermissionRequest " + permissionRequest);
        byte b = 0;
        boolean z = this.c;
        String r = z ? rjc.r(uw0Var.R.V) : am.K0(uw0Var.getUrl(), false);
        String[] resources = permissionRequest.getResources();
        byte b2 = 1;
        if (resources.length != 1) {
            if (resources.length == 2) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                    if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                        zw0 zw0Var = uw0Var.R;
                        ce W = ck.W(zw0Var.a0, zw0Var.e, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, R.raw.permission_request_camera, jh6.a0(null, null, z ? 2131752883 : 2131742387, r), jh6.a0(null, null, z ? 2131752882 : 2131742386, r), new kw0(this, permissionRequest, resources, b));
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
        zw0 zw0Var2 = uw0Var.R;
        if (zw0Var2.a0 == null) {
            permissionRequest.deny();
            return;
        }
        if (zw0Var2.Q0 != null) {
            permissionRequest.grant(resources);
            return;
        }
        str.getClass();
        if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
            zw0 zw0Var3 = uw0Var.R;
            ce W2 = ck.W(zw0Var3.a0, zw0Var3.e, new String[]{"android.permission.CAMERA"}, R.raw.permission_request_camera, jh6.a0(null, null, z ? 2131752881 : 2131742385, r), jh6.a0(null, null, z ? 2131752880 : 2131742384, r), new jw0(this, permissionRequest, str, b2));
            this.a = W2;
            W2.show();
            return;
        }
        if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
            zw0 zw0Var4 = uw0Var.R;
            ce W3 = ck.W(zw0Var4.a0, zw0Var4.e, new String[]{"android.permission.RECORD_AUDIO"}, R.raw.permission_request_microphone, jh6.a0(null, null, z ? 2131752876 : 2131742381, r), jh6.a0(null, null, z ? 2131752875 : 2131742380, r), new jw0(this, permissionRequest, str, b));
            this.a = W3;
            W3.show();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        ce ceVar = this.a;
        uw0 uw0Var = this.e;
        if (ceVar == null) {
            uw0Var.b("onPermissionRequestCanceled: no dialog");
            return;
        }
        uw0Var.b("onPermissionRequestCanceled: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        uw0 uw0Var = this.e;
        zw0 zw0Var = uw0Var.R;
        if (zw0Var == null || zw0Var.x == null) {
            uw0Var.b("onProgressChanged " + i + "%: no container");
            return;
        }
        uw0Var.b("onProgressChanged " + i + "%");
        uw0Var.R.x.accept(Float.valueOf(((float) i) / 100.0f));
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        uw0 uw0Var = this.e;
        HashMap hashMap = uw0Var.Q;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        uw0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(uw0Var.getUrl(), uw0Var.M) || uw0Var.P == null || bitmap.getWidth() > uw0Var.P.getWidth())) {
            uw0Var.P = bitmap;
            uw0Var.M = uw0Var.getUrl();
            uw0Var.N = true;
            uw0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(uw0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(uw0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        uw0 uw0Var = this.e;
        uw0Var.b("onReceivedTitle title=" + str);
        if (!uw0Var.h) {
            uw0Var.K = true;
            uw0Var.L = str;
        }
        zw0 zw0Var = uw0Var.R;
        if (zw0Var != null) {
            zw0Var.F();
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
        uw0 uw0Var = this.e;
        Activity X = am.X(uw0Var.getContext());
        if (X == null) {
            uw0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        zw0 zw0Var = uw0Var.R;
        if (zw0Var == null) {
            uw0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = zw0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        uw0Var.R.y = valueCallback;
        boolean z = fileChooserParams.getMode() == 1;
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        uw0Var.b("onShowFileChooser: true");
        return true;
    }
}
