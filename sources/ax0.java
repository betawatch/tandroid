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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ax0 extends WebChromeClient {
    public ze a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ dx0 e;

    public ax0(dx0 dx0Var, Context context, boolean z, long j) {
        this.e = dx0Var;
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
        lw0 lw0Var;
        dx0 dx0Var = this.e;
        dx0Var.b("onCloseWindow " + webView);
        hx0 hx0Var = dx0Var.U;
        if (hx0Var == null || (lw0Var = hx0Var.c) == null) {
            Runnable runnable = dx0Var.b0;
            if (runnable != null) {
                runnable.run();
                dx0Var.b0 = null;
            }
        } else {
            lw0Var.y0();
        }
        super.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e T;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        dx0 dx0Var = this.e;
        dx0Var.b(str);
        String url = dx0Var.getUrl();
        if (!mk7.w1(t9f.w0).U2()) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebViewClient(new zw0(this, webView2));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
        if (dx0Var.U == null || (T = LaunchActivity.T()) == null) {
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
                    kVar.f.setOpener(dx0Var);
                }
                i++;
            }
        }
        dx0 dx0Var2 = null;
        createArticleViewer.L(null, null, null, null);
        k kVar2 = createArticleViewer.y0[0];
        if (kVar2 != null && kVar2.e()) {
            if (createArticleViewer.y0[0].getWebView() == null) {
                createArticleViewer.y0[0].f.a();
            }
            dx0Var2 = createArticleViewer.y0[0].getWebView();
        }
        if (!TextUtils.isEmpty(url)) {
            dx0Var2.H = url;
        }
        dx0Var.b("onCreateWindow: newWebView=" + dx0Var2);
        if (dx0Var2 == null) {
            createArticleViewer.l(true, true);
            return false;
        }
        ((WebView.WebViewTransport) message.obj).setWebView(dx0Var2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        ze zeVar = this.a;
        dx0 dx0Var = this.e;
        if (zeVar == null) {
            dx0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
            return;
        }
        dx0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        dx0 dx0Var = this.e;
        hx0 hx0Var = dx0Var.U;
        byte b = 0;
        if (hx0Var == null || hx0Var.d0 == null) {
            dx0Var.b("onGeolocationPermissionsShowPrompt: no container");
            callback.invoke(str, false, false);
            return;
        }
        dx0Var.b("onGeolocationPermissionsShowPrompt " + str);
        boolean z = this.c;
        String r = z ? faf.r(dx0Var.U.b0) : nm.L0(dx0Var.getUrl(), false);
        hx0 hx0Var2 = dx0Var.U;
        ze W = qk.W(hx0Var2.d0, hx0Var2.e, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, R.raw.permission_request_location, fj6.a0(null, null, z ? 2131752846 : 2131742217, r), fj6.a0(null, null, z ? 2131752845 : 2131742216, r), new uw0(this, callback, str, b));
        this.a = W;
        W.show();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        boolean[] zArr = {false};
        hx0 hx0Var = this.e.U;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hx0Var == null ? null : hx0Var.e, this.b);
        String k = this.c ? gj3.k(t9f.w0, this.d) : fj6.a0(null, null, 2131742213, str);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = k;
        zeVar.X = str2;
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ww0(zArr, jsResult, (byte) 2));
        zeVar.setOnDismissListener(new xw0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        byte b = 1;
        byte b2 = 0;
        boolean[] zArr = {false};
        hx0 hx0Var = this.e.U;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hx0Var == null ? null : hx0Var.e, this.b);
        String k = this.c ? gj3.k(t9f.w0, this.d) : fj6.a0(null, null, 2131742213, str);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = k;
        zeVar.X = str2;
        alertDialog$Builder.g(fj6.M0(2131752532, null), new ww0(zArr, jsResult, b2));
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ww0(zArr, jsResult, b));
        zeVar.setOnDismissListener(new xw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        hx0 hx0Var = this.e.U;
        ule uleVar = hx0Var == null ? null : hx0Var.e;
        byte b = 0;
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        String k = this.c ? gj3.k(t9f.w0, this.d) : fj6.a0(null, null, 2131742213, str);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = k;
        zeVar.X = str2;
        ox3 ox3Var = new ox3(context, uleVar);
        ox3Var.v0 = true;
        ox3Var.setTextSize(1, 18.0f);
        ane.X(ox3Var, yle.d5, uleVar);
        ane.l(ox3Var, 34, yle.Gi, uleVar);
        ox3Var.setFocusable(true);
        ox3Var.setInputType(147457);
        ane.F(ox3Var, yle.e6, yle.f6, yle.j7, uleVar);
        ox3Var.setImeOptions(6);
        ox3Var.setBackgroundDrawable(null);
        ox3Var.setPadding(0, nm.M(6.0f), 0, nm.M(6.0f));
        ox3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(ox3Var, euh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        zeVar.a = nm.M(292.0f);
        alertDialog$Builder.g(fj6.M0(2131752532, null), new n(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ag(zArr, (Object) jsPromptResult, (Object) ox3Var, (byte) 6));
        alertDialog$Builder.i(new yg(zArr, jsPromptResult, (byte) 8));
        zeVar.S = new vw0(ox3Var, b);
        ox3Var.setOnEditorActionListener(new yw0(zArr, jsPromptResult, ox3Var, alertDialog$Builder.o()));
        nm.h3(new nt0(ox3Var, (byte) 4));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        ze zeVar = this.a;
        if (zeVar != null) {
            zeVar.dismiss();
            this.a = null;
        }
        dx0 dx0Var = this.e;
        if (dx0Var.U == null) {
            dx0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        dx0Var.b("onPermissionRequest " + permissionRequest);
        byte b = 0;
        boolean z = this.c;
        String r = z ? faf.r(dx0Var.U.b0) : nm.L0(dx0Var.getUrl(), false);
        String[] resources = permissionRequest.getResources();
        byte b2 = 1;
        if (resources.length != 1) {
            if (resources.length == 2) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                    if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                        hx0 hx0Var = dx0Var.U;
                        ze W = qk.W(hx0Var.d0, hx0Var.e, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, R.raw.permission_request_camera, fj6.a0(null, null, z ? 2131752851 : 2131742221, r), fj6.a0(null, null, z ? 2131752850 : 2131742220, r), new tw0(this, permissionRequest, resources, b));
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
        hx0 hx0Var2 = dx0Var.U;
        if (hx0Var2.d0 == null) {
            permissionRequest.deny();
            return;
        }
        if (hx0Var2.T0 != null) {
            permissionRequest.grant(resources);
            return;
        }
        str.getClass();
        if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
            hx0 hx0Var3 = dx0Var.U;
            ze W2 = qk.W(hx0Var3.d0, hx0Var3.e, new String[]{"android.permission.CAMERA"}, R.raw.permission_request_camera, fj6.a0(null, null, z ? 2131752849 : 2131742219, r), fj6.a0(null, null, z ? 2131752848 : 2131742218, r), new sw0(this, permissionRequest, str, b2));
            this.a = W2;
            W2.show();
            return;
        }
        if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
            hx0 hx0Var4 = dx0Var.U;
            ze W3 = qk.W(hx0Var4.d0, hx0Var4.e, new String[]{"android.permission.RECORD_AUDIO"}, R.raw.permission_request_microphone, fj6.a0(null, null, z ? 2131752844 : 2131742215, r), fj6.a0(null, null, z ? 2131752843 : 2131742214, r), new sw0(this, permissionRequest, str, b));
            this.a = W3;
            W3.show();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        ze zeVar = this.a;
        dx0 dx0Var = this.e;
        if (zeVar == null) {
            dx0Var.b("onPermissionRequestCanceled: no dialog");
            return;
        }
        dx0Var.b("onPermissionRequestCanceled: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        dx0 dx0Var = this.e;
        hx0 hx0Var = dx0Var.U;
        if (hx0Var == null || hx0Var.x == null) {
            dx0Var.b("onProgressChanged " + i + "%: no container");
            return;
        }
        dx0Var.b("onProgressChanged " + i + "%");
        dx0Var.U.x.accept(Float.valueOf(((float) i) / 100.0f));
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        dx0 dx0Var = this.e;
        HashMap hashMap = dx0Var.T;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        dx0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(dx0Var.getUrl(), dx0Var.P) || dx0Var.S == null || bitmap.getWidth() > dx0Var.S.getWidth())) {
            dx0Var.S = bitmap;
            dx0Var.P = dx0Var.getUrl();
            dx0Var.Q = true;
            dx0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(dx0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(dx0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        dx0 dx0Var = this.e;
        dx0Var.b("onReceivedTitle title=" + str);
        if (!dx0Var.h) {
            dx0Var.N = true;
            dx0Var.O = str;
        }
        hx0 hx0Var = dx0Var.U;
        if (hx0Var != null) {
            hx0Var.F();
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
        dx0 dx0Var = this.e;
        Activity X = nm.X(dx0Var.getContext());
        if (X == null) {
            dx0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        hx0 hx0Var = dx0Var.U;
        if (hx0Var == null) {
            dx0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = hx0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        dx0Var.U.y = valueCallback;
        boolean z = fileChooserParams.getMode() == 1;
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        dx0Var.b("onShowFileChooser: true");
        return true;
    }
}
