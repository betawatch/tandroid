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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class pw0 extends WebChromeClient {
    public bf a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ sw0 e;

    public pw0(sw0 sw0Var, Context context, boolean z, long j) {
        this.e = sw0Var;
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
        aw0 aw0Var;
        sw0 sw0Var = this.e;
        sw0Var.b("onCloseWindow " + webView);
        ww0 ww0Var = sw0Var.U;
        if (ww0Var == null || (aw0Var = ww0Var.c) == null) {
            Runnable runnable = sw0Var.b0;
            if (runnable != null) {
                runnable.run();
                sw0Var.b0 = null;
            }
        } else {
            aw0Var.Y();
        }
        super.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e T;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        sw0 sw0Var = this.e;
        sw0Var.b(str);
        String url = sw0Var.getUrl();
        if (!gg7.w1(zhf.w0).U2()) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebViewClient(new ow0(this, webView2));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
        if (sw0Var.U == null || (T = LaunchActivity.T()) == null) {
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
                    kVar.f.setOpener(sw0Var);
                }
                i++;
            }
        }
        sw0 sw0Var2 = null;
        createArticleViewer.L(null, null, null, null);
        k kVar2 = createArticleViewer.y0[0];
        if (kVar2 != null && kVar2.e()) {
            if (createArticleViewer.y0[0].getWebView() == null) {
                createArticleViewer.y0[0].f.a();
            }
            sw0Var2 = createArticleViewer.y0[0].getWebView();
        }
        if (!TextUtils.isEmpty(url)) {
            sw0Var2.H = url;
        }
        sw0Var.b("onCreateWindow: newWebView=" + sw0Var2);
        if (sw0Var2 == null) {
            createArticleViewer.l(true, true);
            return false;
        }
        ((WebView.WebViewTransport) message.obj).setWebView(sw0Var2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        bf bfVar = this.a;
        sw0 sw0Var = this.e;
        if (bfVar == null) {
            sw0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
            return;
        }
        sw0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        sw0 sw0Var = this.e;
        ww0 ww0Var = sw0Var.U;
        byte b = 0;
        if (ww0Var == null || ww0Var.d0 == null) {
            sw0Var.b("onGeolocationPermissionsShowPrompt: no container");
            callback.invoke(str, false, false);
            return;
        }
        sw0Var.b("onGeolocationPermissionsShowPrompt " + str);
        boolean z = this.c;
        String r = z ? iif.r(sw0Var.U.b0) : pm.L0(sw0Var.getUrl(), false);
        ww0 ww0Var2 = sw0Var.U;
        bf W = sk.W(ww0Var2.d0, ww0Var2.e, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, R.raw.permission_request_location, rf6.a0(null, null, z ? 2131752846 : 2131742215, r), rf6.a0(null, null, z ? 2131752845 : 2131742214, r), new jw0(this, callback, str, b));
        this.a = W;
        W.show();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        boolean[] zArr = {false};
        ww0 ww0Var = this.e.U;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ww0Var == null ? null : ww0Var.e, this.b);
        String k = this.c ? nth.k(zhf.w0, this.d) : rf6.a0(null, null, 2131742211, str);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = k;
        bfVar.X = str2;
        alertDialog$Builder.j(rf6.M0(2131747363, null), new lw0(zArr, jsResult, (byte) 2));
        bfVar.setOnDismissListener(new mw0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        byte b = 1;
        byte b2 = 0;
        boolean[] zArr = {false};
        ww0 ww0Var = this.e.U;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ww0Var == null ? null : ww0Var.e, this.b);
        String k = this.c ? nth.k(zhf.w0, this.d) : rf6.a0(null, null, 2131742211, str);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = k;
        bfVar.X = str2;
        alertDialog$Builder.g(rf6.M0(2131752532, null), new lw0(zArr, jsResult, b2));
        alertDialog$Builder.j(rf6.M0(2131747363, null), new lw0(zArr, jsResult, b));
        bfVar.setOnDismissListener(new mw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        ww0 ww0Var = this.e.U;
        wue wueVar = ww0Var == null ? null : ww0Var.e;
        byte b = 0;
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        String k = this.c ? nth.k(zhf.w0, this.d) : rf6.a0(null, null, 2131742211, str);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = k;
        bfVar.X = str2;
        xv3 xv3Var = new xv3(context, wueVar);
        xv3Var.v0 = true;
        xv3Var.setTextSize(1, 18.0f);
        bwe.X(xv3Var, ave.d5, wueVar);
        bwe.l(xv3Var, 34, ave.Gi, wueVar);
        xv3Var.setFocusable(true);
        xv3Var.setInputType(147457);
        bwe.F(xv3Var, ave.e6, ave.f6, ave.j7, wueVar);
        xv3Var.setImeOptions(6);
        xv3Var.setBackgroundDrawable(null);
        xv3Var.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        xv3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(xv3Var, g2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        bfVar.a = pm.M(292.0f);
        alertDialog$Builder.g(rf6.M0(2131752532, null), new n(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(rf6.M0(2131747363, null), new cg(zArr, (Object) jsPromptResult, (Object) xv3Var, (byte) 6));
        alertDialog$Builder.i(new ah(zArr, jsPromptResult, (byte) 8));
        bfVar.S = new kw0(xv3Var, b);
        xv3Var.setOnEditorActionListener(new nw0(zArr, jsPromptResult, xv3Var, alertDialog$Builder.o()));
        pm.h3(new ct0(xv3Var, (byte) 4));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        bf bfVar = this.a;
        if (bfVar != null) {
            bfVar.dismiss();
            this.a = null;
        }
        sw0 sw0Var = this.e;
        if (sw0Var.U == null) {
            sw0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        sw0Var.b("onPermissionRequest " + permissionRequest);
        byte b = 0;
        boolean z = this.c;
        String r = z ? iif.r(sw0Var.U.b0) : pm.L0(sw0Var.getUrl(), false);
        String[] resources = permissionRequest.getResources();
        byte b2 = 1;
        if (resources.length != 1) {
            if (resources.length == 2) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                    if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                        ww0 ww0Var = sw0Var.U;
                        bf W = sk.W(ww0Var.d0, ww0Var.e, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, R.raw.permission_request_camera, rf6.a0(null, null, z ? 2131752851 : 2131742219, r), rf6.a0(null, null, z ? 2131752850 : 2131742218, r), new iw0(this, permissionRequest, resources, b));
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
        ww0 ww0Var2 = sw0Var.U;
        if (ww0Var2.d0 == null) {
            permissionRequest.deny();
            return;
        }
        if (ww0Var2.T0 != null) {
            permissionRequest.grant(resources);
            return;
        }
        str.getClass();
        if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
            ww0 ww0Var3 = sw0Var.U;
            bf W2 = sk.W(ww0Var3.d0, ww0Var3.e, new String[]{"android.permission.CAMERA"}, R.raw.permission_request_camera, rf6.a0(null, null, z ? 2131752849 : 2131742217, r), rf6.a0(null, null, z ? 2131752848 : 2131742216, r), new hw0(this, permissionRequest, str, b2));
            this.a = W2;
            W2.show();
            return;
        }
        if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
            ww0 ww0Var4 = sw0Var.U;
            bf W3 = sk.W(ww0Var4.d0, ww0Var4.e, new String[]{"android.permission.RECORD_AUDIO"}, R.raw.permission_request_microphone, rf6.a0(null, null, z ? 2131752844 : 2131742213, r), rf6.a0(null, null, z ? 2131752843 : 2131742212, r), new hw0(this, permissionRequest, str, b));
            this.a = W3;
            W3.show();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        bf bfVar = this.a;
        sw0 sw0Var = this.e;
        if (bfVar == null) {
            sw0Var.b("onPermissionRequestCanceled: no dialog");
            return;
        }
        sw0Var.b("onPermissionRequestCanceled: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        sw0 sw0Var = this.e;
        ww0 ww0Var = sw0Var.U;
        if (ww0Var == null || ww0Var.x == null) {
            sw0Var.b("onProgressChanged " + i + "%: no container");
            return;
        }
        sw0Var.b("onProgressChanged " + i + "%");
        sw0Var.U.x.accept(Float.valueOf(((float) i) / 100.0f));
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        sw0 sw0Var = this.e;
        HashMap hashMap = sw0Var.T;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        sw0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(sw0Var.getUrl(), sw0Var.P) || sw0Var.S == null || bitmap.getWidth() > sw0Var.S.getWidth())) {
            sw0Var.S = bitmap;
            sw0Var.P = sw0Var.getUrl();
            sw0Var.Q = true;
            sw0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(sw0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(sw0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        sw0 sw0Var = this.e;
        sw0Var.b("onReceivedTitle title=" + str);
        if (!sw0Var.h) {
            sw0Var.N = true;
            sw0Var.O = str;
        }
        ww0 ww0Var = sw0Var.U;
        if (ww0Var != null) {
            ww0Var.F();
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
        sw0 sw0Var = this.e;
        Activity X = pm.X(sw0Var.getContext());
        if (X == null) {
            sw0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        ww0 ww0Var = sw0Var.U;
        if (ww0Var == null) {
            sw0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = ww0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        sw0Var.U.y = valueCallback;
        boolean z = fileChooserParams.getMode() == 1;
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        sw0Var.b("onShowFileChooser: true");
        return true;
    }
}
