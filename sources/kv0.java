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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class kv0 extends WebChromeClient {
    public hd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ nv0 e;

    public kv0(nv0 nv0Var, Context context, boolean z, long j) {
        this.e = nv0Var;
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
        uu0 uu0Var;
        nv0 nv0Var = this.e;
        nv0Var.b("onCloseWindow " + webView);
        rv0 rv0Var = nv0Var.R;
        if (rv0Var == null || (uu0Var = rv0Var.c) == null) {
            Runnable runnable = nv0Var.V;
            if (runnable != null) {
                runnable.run();
                nv0Var.V = null;
            }
        } else {
            uu0Var.z();
        }
        super.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        nv0 nv0Var = this.e;
        nv0Var.b(str);
        String url = nv0Var.getUrl();
        if (!ce7.s1(pdc.t0).S2()) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebViewClient(new jv0(this, webView2));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
        if (nv0Var.R == null || (S = LaunchActivity.S()) == null) {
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
                    mVar.f.setOpener(nv0Var);
                }
                i++;
            }
        }
        nv0 nv0Var2 = null;
        createArticleViewer.L(null, null, null, null);
        m mVar2 = createArticleViewer.v0[0];
        if (mVar2 != null && mVar2.e()) {
            if (createArticleViewer.v0[0].getWebView() == null) {
                createArticleViewer.v0[0].f.a();
            }
            nv0Var2 = createArticleViewer.v0[0].getWebView();
        }
        if (!TextUtils.isEmpty(url)) {
            nv0Var2.E = url;
        }
        nv0Var.b("onCreateWindow: newWebView=" + nv0Var2);
        if (nv0Var2 == null) {
            createArticleViewer.l(true, true);
            return false;
        }
        ((WebView.WebViewTransport) message.obj).setWebView(nv0Var2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        hd hdVar = this.a;
        nv0 nv0Var = this.e;
        if (hdVar == null) {
            nv0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
            return;
        }
        nv0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        nv0 nv0Var = this.e;
        rv0 rv0Var = nv0Var.R;
        byte b = 0;
        if (rv0Var == null || rv0Var.a0 == null) {
            nv0Var.b("onGeolocationPermissionsShowPrompt: no container");
            callback.invoke(str, false, false);
            return;
        }
        nv0Var.b("onGeolocationPermissionsShowPrompt " + str);
        boolean z = this.c;
        String r = z ? cec.r(nv0Var.R.V) : gl.K0(nv0Var.getUrl(), false);
        rv0 rv0Var2 = nv0Var.R;
        hd W = ij.W(rv0Var2.a0, rv0Var2.e, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, R.raw.permission_request_location, sc6.a0(null, null, z ? 2131752876 : 2131742529, r), sc6.a0(null, null, z ? 2131752875 : 2131742528, r), new dv0(this, callback, str, b));
        this.a = W;
        W.show();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        boolean[] zArr = {false};
        rv0 rv0Var = this.e.R;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rv0Var == null ? null : rv0Var.e, this.b);
        String k = this.c ? fg3.k(pdc.t0, this.d) : sc6.a0(null, null, 2131742525, str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = k;
        hdVar.U = str2;
        alertDialog$Builder.j(sc6.M0(2131747550, null), new gv0(zArr, jsResult, (byte) 2));
        hdVar.setOnDismissListener(new hv0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        byte b = 1;
        byte b2 = 0;
        boolean[] zArr = {false};
        rv0 rv0Var = this.e.R;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rv0Var == null ? null : rv0Var.e, this.b);
        String k = this.c ? fg3.k(pdc.t0, this.d) : sc6.a0(null, null, 2131742525, str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = k;
        hdVar.U = str2;
        alertDialog$Builder.g(sc6.M0(2131752562, null), new gv0(zArr, jsResult, b2));
        alertDialog$Builder.j(sc6.M0(2131747550, null), new gv0(zArr, jsResult, b));
        hdVar.setOnDismissListener(new hv0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        rv0 rv0Var = this.e.R;
        kqb kqbVar = rv0Var == null ? null : rv0Var.e;
        byte b = 0;
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        String k = this.c ? fg3.k(pdc.t0, this.d) : sc6.a0(null, null, 2131742525, str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = k;
        hdVar.U = str2;
        hu3 hu3Var = new hu3(context, kqbVar);
        hu3Var.s0 = true;
        hu3Var.setTextSize(1, 18.0f);
        nrb.X(hu3Var, pqb.j5, kqbVar);
        nrb.l(hu3Var, 34, pqb.Oi, kqbVar);
        hu3Var.setFocusable(true);
        hu3Var.setInputType(147457);
        nrb.F(hu3Var, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        hu3Var.setImeOptions(6);
        hu3Var.setBackgroundDrawable(null);
        hu3Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        hu3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(hu3Var, que.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        alertDialog$Builder.g(sc6.M0(2131752562, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(sc6.M0(2131747550, null), new he(zArr, (Object) jsPromptResult, (Object) hu3Var, (byte) 6));
        alertDialog$Builder.i(new ff(zArr, jsPromptResult, (byte) 8));
        hdVar.P = new ev0(hu3Var, b);
        hu3Var.setOnEditorActionListener(new iv0(zArr, jsPromptResult, hu3Var, alertDialog$Builder.o(), (byte) 0));
        gl.d3(new fv0(hu3Var, b));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        hd hdVar = this.a;
        if (hdVar != null) {
            hdVar.dismiss();
            this.a = null;
        }
        nv0 nv0Var = this.e;
        if (nv0Var.R == null) {
            nv0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        nv0Var.b("onPermissionRequest " + permissionRequest);
        byte b = 0;
        boolean z = this.c;
        String r = z ? cec.r(nv0Var.R.V) : gl.K0(nv0Var.getUrl(), false);
        String[] resources = permissionRequest.getResources();
        byte b2 = 1;
        if (resources.length != 1) {
            if (resources.length == 2) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                    if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                        rv0 rv0Var = nv0Var.R;
                        hd W = ij.W(rv0Var.a0, rv0Var.e, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, R.raw.permission_request_camera, sc6.a0(null, null, z ? 2131752881 : 2131742533, r), sc6.a0(null, null, z ? 2131752880 : 2131742532, r), new cv0(this, permissionRequest, resources, b));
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
        rv0 rv0Var2 = nv0Var.R;
        if (rv0Var2.a0 == null) {
            permissionRequest.deny();
            return;
        }
        if (rv0Var2.Q0 != null) {
            permissionRequest.grant(resources);
            return;
        }
        str.getClass();
        if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
            rv0 rv0Var3 = nv0Var.R;
            hd W2 = ij.W(rv0Var3.a0, rv0Var3.e, new String[]{"android.permission.CAMERA"}, R.raw.permission_request_camera, sc6.a0(null, null, z ? 2131752879 : 2131742531, r), sc6.a0(null, null, z ? 2131752878 : 2131742530, r), new bv0(this, permissionRequest, str, b2));
            this.a = W2;
            W2.show();
            return;
        }
        if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
            rv0 rv0Var4 = nv0Var.R;
            hd W3 = ij.W(rv0Var4.a0, rv0Var4.e, new String[]{"android.permission.RECORD_AUDIO"}, R.raw.permission_request_microphone, sc6.a0(null, null, z ? 2131752874 : 2131742527, r), sc6.a0(null, null, z ? 2131752873 : 2131742526, r), new bv0(this, permissionRequest, str, b));
            this.a = W3;
            W3.show();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        hd hdVar = this.a;
        nv0 nv0Var = this.e;
        if (hdVar == null) {
            nv0Var.b("onPermissionRequestCanceled: no dialog");
            return;
        }
        nv0Var.b("onPermissionRequestCanceled: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        nv0 nv0Var = this.e;
        rv0 rv0Var = nv0Var.R;
        if (rv0Var == null || rv0Var.x == null) {
            nv0Var.b("onProgressChanged " + i + "%: no container");
            return;
        }
        nv0Var.b("onProgressChanged " + i + "%");
        nv0Var.R.x.accept(Float.valueOf(((float) i) / 100.0f));
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        nv0 nv0Var = this.e;
        HashMap hashMap = nv0Var.Q;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        nv0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(nv0Var.getUrl(), nv0Var.M) || nv0Var.P == null || bitmap.getWidth() > nv0Var.P.getWidth())) {
            nv0Var.P = bitmap;
            nv0Var.M = nv0Var.getUrl();
            nv0Var.N = true;
            nv0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(nv0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(nv0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        nv0 nv0Var = this.e;
        nv0Var.b("onReceivedTitle title=" + str);
        if (!nv0Var.h) {
            nv0Var.K = true;
            nv0Var.L = str;
        }
        rv0 rv0Var = nv0Var.R;
        if (rv0Var != null) {
            rv0Var.F();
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
        nv0 nv0Var = this.e;
        Activity X = gl.X(nv0Var.getContext());
        if (X == null) {
            nv0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        rv0 rv0Var = nv0Var.R;
        if (rv0Var == null) {
            nv0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = rv0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        nv0Var.R.y = valueCallback;
        boolean z = fileChooserParams.getMode() == 1;
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        nv0Var.b("onShowFileChooser: true");
        return true;
    }
}
