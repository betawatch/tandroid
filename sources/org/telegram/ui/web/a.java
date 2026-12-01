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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements shc {
    public final /* synthetic */ sxb a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ txb c;
    public final /* synthetic */ j3d d;
    public final /* synthetic */ shc e;

    public /* synthetic */ a(sxb sxbVar, boolean[] zArr, txb txbVar, j3d j3dVar, shc shcVar) {
        this.a = sxbVar;
        this.b = zArr;
        this.c = txbVar;
        this.d = j3dVar;
        this.e = shcVar;
    }

    @Override // shc
    public final void a(Object obj) {
        sxb sxbVar = this.a;
        boolean[] zArr = this.b;
        txb txbVar = this.c;
        j3d j3dVar = this.d;
        shc shcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        txb.a(sxbVar);
        if (zArr[0]) {
            return;
        }
        sxb d = txb.d(txbVar, "readHTML");
        String str = j3dVar.a;
        final tu0 tu0Var = new tu0(d, zArr, txbVar, j3dVar, shcVar, (byte) 9);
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
        final aw8 aw8Var = new aw8(context, (byte) 23);
        ((ViewGroup) rootView).addView(aw8Var);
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
        webView.setWebViewClient(new e3d(j3dVar, inputStream));
        webView.setWebChromeClient(new f3d());
        aw8Var.addView(webView, uxe.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                gl.d3(new s1b(zArr2, webView, aw8Var, str2, tu0Var, (byte) 11));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
