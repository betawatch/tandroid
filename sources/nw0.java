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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class nw0 extends WebChromeClient {
    public wd a;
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
        uw0 uw0Var = qw0Var.R;
        if (uw0Var == null || (yv0Var = uw0Var.c) == null) {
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
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        qw0 qw0Var = this.e;
        qw0Var.b(str);
        String url = qw0Var.getUrl();
        if (!qh7.s1(uic.t0).S2()) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebViewClient(new mw0(this, webView2));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
        if (qw0Var.R == null || (S = LaunchActivity.S()) == null) {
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
        wd wdVar = this.a;
        qw0 qw0Var = this.e;
        if (wdVar == null) {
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
        uw0 uw0Var = qw0Var.R;
        byte b = 0;
        if (uw0Var == null || uw0Var.a0 == null) {
            qw0Var.b("onGeolocationPermissionsShowPrompt: no container");
            callback.invoke(str, false, false);
            return;
        }
        qw0Var.b("onGeolocationPermissionsShowPrompt " + str);
        boolean z = this.c;
        String r = z ? ijc.r(qw0Var.R.V) : ul.K0(qw0Var.getUrl(), false);
        uw0 uw0Var2 = qw0Var.R;
        wd W = xj.W(uw0Var2.a0, uw0Var2.e, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, R.raw.permission_request_location, fg6.a0(null, null, z ? 2131752877 : 2131742406, r), fg6.a0(null, null, z ? 2131752876 : 2131742405, r), new hw0(this, callback, str, b));
        this.a = W;
        W.show();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        boolean[] zArr = {false};
        uw0 uw0Var = this.e.R;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uw0Var == null ? null : uw0Var.e, this.b);
        String k = this.c ? ai3.k(uic.t0, this.d) : fg6.a0(null, null, 2131742402, str);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = k;
        wdVar.U = str2;
        alertDialog$Builder.j(fg6.M0(2131747506, null), new jw0(zArr, jsResult, (byte) 2));
        wdVar.setOnDismissListener(new kw0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        byte b = 1;
        byte b2 = 0;
        boolean[] zArr = {false};
        uw0 uw0Var = this.e.R;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uw0Var == null ? null : uw0Var.e, this.b);
        String k = this.c ? ai3.k(uic.t0, this.d) : fg6.a0(null, null, 2131742402, str);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = k;
        wdVar.U = str2;
        alertDialog$Builder.g(fg6.M0(2131752563, null), new jw0(zArr, jsResult, b2));
        alertDialog$Builder.j(fg6.M0(2131747506, null), new jw0(zArr, jsResult, b));
        wdVar.setOnDismissListener(new kw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        uw0 uw0Var = this.e.R;
        nvb nvbVar = uw0Var == null ? null : uw0Var.e;
        byte b = 0;
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        String k = this.c ? ai3.k(uic.t0, this.d) : fg6.a0(null, null, 2131742402, str);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = k;
        wdVar.U = str2;
        fw3 fw3Var = new fw3(context, nvbVar);
        fw3Var.s0 = true;
        fw3Var.setTextSize(1, 18.0f);
        qwb.X(fw3Var, svb.j5, nvbVar);
        qwb.l(fw3Var, 34, svb.Mi, nvbVar);
        fw3Var.setFocusable(true);
        fw3Var.setInputType(147457);
        qwb.F(fw3Var, svb.k6, svb.l6, svb.p7, nvbVar);
        fw3Var.setImeOptions(6);
        fw3Var.setBackgroundDrawable(null);
        fw3Var.setPadding(0, ul.M(6.0f), 0, ul.M(6.0f));
        fw3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(fw3Var, n0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        wdVar.a = ul.M(292.0f);
        alertDialog$Builder.g(fg6.M0(2131752563, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(fg6.M0(2131747506, null), new we(zArr, (Object) jsPromptResult, (Object) fw3Var, (byte) 6));
        alertDialog$Builder.i(new vf(zArr, jsPromptResult, (byte) 8));
        wdVar.P = new iw0(fw3Var, b);
        fw3Var.setOnEditorActionListener(new lw0(zArr, jsPromptResult, fw3Var, alertDialog$Builder.o()));
        ul.e3(new ys0(fw3Var, (byte) 2));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        wd wdVar = this.a;
        if (wdVar != null) {
            wdVar.dismiss();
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
        String r = z ? ijc.r(qw0Var.R.V) : ul.K0(qw0Var.getUrl(), false);
        String[] resources = permissionRequest.getResources();
        byte b2 = 1;
        if (resources.length != 1) {
            if (resources.length == 2) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                    if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                        uw0 uw0Var = qw0Var.R;
                        wd W = xj.W(uw0Var.a0, uw0Var.e, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, R.raw.permission_request_camera, fg6.a0(null, null, z ? 2131752882 : 2131742410, r), fg6.a0(null, null, z ? 2131752881 : 2131742409, r), new gw0(this, permissionRequest, resources, b));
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
        uw0 uw0Var2 = qw0Var.R;
        if (uw0Var2.a0 == null) {
            permissionRequest.deny();
            return;
        }
        if (uw0Var2.Q0 != null) {
            permissionRequest.grant(resources);
            return;
        }
        str.getClass();
        if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
            uw0 uw0Var3 = qw0Var.R;
            wd W2 = xj.W(uw0Var3.a0, uw0Var3.e, new String[]{"android.permission.CAMERA"}, R.raw.permission_request_camera, fg6.a0(null, null, z ? 2131752880 : 2131742408, r), fg6.a0(null, null, z ? 2131752879 : 2131742407, r), new fw0(this, permissionRequest, str, b2));
            this.a = W2;
            W2.show();
            return;
        }
        if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
            uw0 uw0Var4 = qw0Var.R;
            wd W3 = xj.W(uw0Var4.a0, uw0Var4.e, new String[]{"android.permission.RECORD_AUDIO"}, R.raw.permission_request_microphone, fg6.a0(null, null, z ? 2131752875 : 2131742404, r), fg6.a0(null, null, z ? 2131752874 : 2131742403, r), new fw0(this, permissionRequest, str, b));
            this.a = W3;
            W3.show();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        wd wdVar = this.a;
        qw0 qw0Var = this.e;
        if (wdVar == null) {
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
        uw0 uw0Var = qw0Var.R;
        if (uw0Var == null || uw0Var.x == null) {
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
        uw0 uw0Var = qw0Var.R;
        if (uw0Var != null) {
            uw0Var.F();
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
        Activity X = ul.X(qw0Var.getContext());
        if (X == null) {
            qw0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        uw0 uw0Var = qw0Var.R;
        if (uw0Var == null) {
            qw0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = uw0Var.y;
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
