package org.telegram.ui.web;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.io.InputStream;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements vhc {
    public final /* synthetic */ uxb a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ vxb c;
    public final /* synthetic */ k3d d;
    public final /* synthetic */ vhc e;

    public /* synthetic */ a(uxb uxbVar, boolean[] zArr, vxb vxbVar, k3d k3dVar, vhc vhcVar) {
        this.a = uxbVar;
        this.b = zArr;
        this.c = vxbVar;
        this.d = k3dVar;
        this.e = vhcVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        uxb uxbVar = this.a;
        boolean[] zArr = this.b;
        vxb vxbVar = this.c;
        k3d k3dVar = this.d;
        vhc vhcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        vxb.a(uxbVar);
        if (zArr[0]) {
            return;
        }
        uxb d = vxb.d(vxbVar, "readHTML");
        String str = k3dVar.a;
        final tu0 tu0Var = new tu0(d, zArr, vxbVar, k3dVar, vhcVar, (byte) 9);
        if (inputStream == null) {
            tu0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = gl.X(context);
        if (X == null) {
            tu0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            tu0Var.a(null);
            return;
        }
        final bw8 bw8Var = new bw8(context, (byte) 23);
        ((ViewGroup) rootView).addView(bw8Var);
        final WebView webView = new WebView(context);
        WebSettings settings = webView.getSettings();
        settings.setAllowContentAccess(false);
        settings.setDatabaseEnabled(false);
        settings.setAllowFileAccess(false);
        settings.setJavaScriptEnabled(true);
        settings.setSaveFormData(false);
        settings.setGeolocationEnabled(false);
        settings.setDomStorageEnabled(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        webView.setWebViewClient(new f3d(k3dVar, inputStream));
        webView.setWebChromeClient(new g3d());
        bw8Var.addView(webView, vxe.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                gl.d3(new t1b(zArr2, webView, bw8Var, str2, tu0Var, (byte) 11));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
