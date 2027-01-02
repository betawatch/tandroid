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
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lw0 extends WebChromeClient {
    public bf a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ow0 e;

    public lw0(ow0 ow0Var, Context context, boolean z, long j) {
        this.e = ow0Var;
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
        wv0 wv0Var;
        ow0 ow0Var = this.e;
        ow0Var.b("onCloseWindow " + webView);
        sw0 sw0Var = ow0Var.U;
        if (sw0Var == null || (wv0Var = sw0Var.c) == null) {
            Runnable runnable = ow0Var.b0;
            if (runnable != null) {
                runnable.run();
                ow0Var.b0 = null;
            }
        } else {
            wv0Var.m1();
        }
        super.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e T;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        ow0 ow0Var = this.e;
        ow0Var.b(str);
        String url = ow0Var.getUrl();
        if (!rd7.w1(yhf.w0).U2()) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebViewClient(new kw0(this, webView2));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
        if (ow0Var.U == null || (T = LaunchActivity.T()) == null) {
            return false;
        }
        if (T.getParentLayout() instanceof ActionBarLayout) {
            T = ((ActionBarLayout) T.getParentLayout()).getSheetFragment();
        }
        l createArticleViewer = T.createArticleViewer(true);
        if (createArticleViewer.y0 != null) {
            int i = 0;
            while (true) {
                k[] kVarArr = createArticleViewer.y0;
                if (i >= kVarArr.length) {
                    break;
                }
                k kVar = kVarArr[i];
                if (kVar != null) {
                    kVar.f.setOpener(ow0Var);
                }
                i++;
            }
        }
        ow0 ow0Var2 = null;
        createArticleViewer.L(null, null, null, null);
        k kVar2 = createArticleViewer.y0[0];
        if (kVar2 != null && kVar2.e()) {
            if (createArticleViewer.y0[0].getWebView() == null) {
                createArticleViewer.y0[0].f.a();
            }
            ow0Var2 = createArticleViewer.y0[0].getWebView();
        }
        if (!TextUtils.isEmpty(url)) {
            ow0Var2.H = url;
        }
        ow0Var.b("onCreateWindow: newWebView=" + ow0Var2);
        if (ow0Var2 == null) {
            createArticleViewer.l(true, true);
            return false;
        }
        ((WebView.WebViewTransport) message.obj).setWebView(ow0Var2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        bf bfVar = this.a;
        ow0 ow0Var = this.e;
        if (bfVar == null) {
            ow0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
            return;
        }
        ow0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        ow0 ow0Var = this.e;
        sw0 sw0Var = ow0Var.U;
        byte b = 0;
        if (sw0Var == null || sw0Var.d0 == null) {
            ow0Var.b("onGeolocationPermissionsShowPrompt: no container");
            callback.invoke(str, false, false);
            return;
        }
        ow0Var.b("onGeolocationPermissionsShowPrompt " + str);
        boolean z = this.c;
        String r = z ? hif.r(ow0Var.U.b0) : pm.L0(ow0Var.getUrl(), false);
        sw0 sw0Var2 = ow0Var.U;
        bf W = sk.W(sw0Var2.d0, sw0Var2.e, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, R.raw.permission_request_location, md6.a0(null, null, z ? 2131752846 : 2131742153, r), md6.a0(null, null, z ? 2131752845 : 2131742152, r), new fw0(this, callback, str, b));
        this.a = W;
        W.show();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        boolean[] zArr = {false};
        sw0 sw0Var = this.e.U;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sw0Var == null ? null : sw0Var.e, this.b);
        String k = this.c ? pth.k(yhf.w0, this.d) : md6.a0(null, null, 2131742149, str);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = k;
        bfVar.X = str2;
        alertDialog$Builder.j(md6.M0(2131747363, null), new hw0(zArr, jsResult, (byte) 2));
        bfVar.setOnDismissListener(new iw0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        byte b = 1;
        byte b2 = 0;
        boolean[] zArr = {false};
        sw0 sw0Var = this.e.U;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sw0Var == null ? null : sw0Var.e, this.b);
        String k = this.c ? pth.k(yhf.w0, this.d) : md6.a0(null, null, 2131742149, str);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = k;
        bfVar.X = str2;
        alertDialog$Builder.g(md6.M0(2131752532, null), new hw0(zArr, jsResult, b2));
        alertDialog$Builder.j(md6.M0(2131747363, null), new hw0(zArr, jsResult, b));
        bfVar.setOnDismissListener(new iw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        sw0 sw0Var = this.e.U;
        ave aveVar = sw0Var == null ? null : sw0Var.e;
        byte b = 0;
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        String k = this.c ? pth.k(yhf.w0, this.d) : md6.a0(null, null, 2131742149, str);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = k;
        bfVar.X = str2;
        ou3 ou3Var = new ou3(context, aveVar);
        ou3Var.v0 = true;
        ou3Var.setTextSize(1, 18.0f);
        fwe.X(ou3Var, eve.d5, aveVar);
        fwe.l(ou3Var, 34, eve.Gi, aveVar);
        ou3Var.setFocusable(true);
        ou3Var.setInputType(147457);
        fwe.F(ou3Var, eve.e6, eve.f6, eve.j7, aveVar);
        ou3Var.setImeOptions(6);
        ou3Var.setBackgroundDrawable(null);
        ou3Var.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        ou3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(ou3Var, f2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        bfVar.a = pm.M(292.0f);
        alertDialog$Builder.g(md6.M0(2131752532, null), new n(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(md6.M0(2131747363, null), new eg(zArr, (Object) jsPromptResult, (Object) ou3Var, (byte) 6));
        alertDialog$Builder.i(new ch(zArr, jsPromptResult, (byte) 8));
        bfVar.S = new gw0(ou3Var, b);
        ou3Var.setOnEditorActionListener(new jw0(zArr, jsPromptResult, ou3Var, alertDialog$Builder.o()));
        pm.h3(new zs0(ou3Var, (byte) 4));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        bf bfVar = this.a;
        if (bfVar != null) {
            bfVar.dismiss();
            this.a = null;
        }
        ow0 ow0Var = this.e;
        if (ow0Var.U == null) {
            ow0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        ow0Var.b("onPermissionRequest " + permissionRequest);
        byte b = 0;
        boolean z = this.c;
        String r = z ? hif.r(ow0Var.U.b0) : pm.L0(ow0Var.getUrl(), false);
        String[] resources = permissionRequest.getResources();
        byte b2 = 1;
        if (resources.length != 1) {
            if (resources.length == 2) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                    if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                        sw0 sw0Var = ow0Var.U;
                        bf W = sk.W(sw0Var.d0, sw0Var.e, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, R.raw.permission_request_camera, md6.a0(null, null, z ? 2131752851 : 2131742157, r), md6.a0(null, null, z ? 2131752850 : 2131742156, r), new ew0(this, permissionRequest, resources, b));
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
        sw0 sw0Var2 = ow0Var.U;
        if (sw0Var2.d0 == null) {
            permissionRequest.deny();
            return;
        }
        if (sw0Var2.T0 != null) {
            permissionRequest.grant(resources);
            return;
        }
        str.getClass();
        if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
            sw0 sw0Var3 = ow0Var.U;
            bf W2 = sk.W(sw0Var3.d0, sw0Var3.e, new String[]{"android.permission.CAMERA"}, R.raw.permission_request_camera, md6.a0(null, null, z ? 2131752849 : 2131742155, r), md6.a0(null, null, z ? 2131752848 : 2131742154, r), new dw0(this, permissionRequest, str, b2));
            this.a = W2;
            W2.show();
            return;
        }
        if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
            sw0 sw0Var4 = ow0Var.U;
            bf W3 = sk.W(sw0Var4.d0, sw0Var4.e, new String[]{"android.permission.RECORD_AUDIO"}, R.raw.permission_request_microphone, md6.a0(null, null, z ? 2131752844 : 2131742151, r), md6.a0(null, null, z ? 2131752843 : 2131742150, r), new dw0(this, permissionRequest, str, b));
            this.a = W3;
            W3.show();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        bf bfVar = this.a;
        ow0 ow0Var = this.e;
        if (bfVar == null) {
            ow0Var.b("onPermissionRequestCanceled: no dialog");
            return;
        }
        ow0Var.b("onPermissionRequestCanceled: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        ow0 ow0Var = this.e;
        sw0 sw0Var = ow0Var.U;
        if (sw0Var == null || sw0Var.x == null) {
            ow0Var.b("onProgressChanged " + i + "%: no container");
            return;
        }
        ow0Var.b("onProgressChanged " + i + "%");
        ow0Var.U.x.accept(Float.valueOf(((float) i) / 100.0f));
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        ow0 ow0Var = this.e;
        HashMap hashMap = ow0Var.T;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        ow0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(ow0Var.getUrl(), ow0Var.P) || ow0Var.S == null || bitmap.getWidth() > ow0Var.S.getWidth())) {
            ow0Var.S = bitmap;
            ow0Var.P = ow0Var.getUrl();
            ow0Var.Q = true;
            ow0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(ow0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(ow0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        ow0 ow0Var = this.e;
        ow0Var.b("onReceivedTitle title=" + str);
        if (!ow0Var.h) {
            ow0Var.N = true;
            ow0Var.O = str;
        }
        sw0 sw0Var = ow0Var.U;
        if (sw0Var != null) {
            sw0Var.F();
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
        ow0 ow0Var = this.e;
        Activity X = pm.X(ow0Var.getContext());
        if (X == null) {
            ow0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        sw0 sw0Var = ow0Var.U;
        if (sw0Var == null) {
            ow0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = sw0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        ow0Var.U.y = valueCallback;
        boolean z = fileChooserParams.getMode() == 1;
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        ow0Var.b("onShowFileChooser: true");
        return true;
    }
}
