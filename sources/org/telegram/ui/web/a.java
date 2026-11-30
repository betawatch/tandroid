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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements ngc {
    public final /* synthetic */ mwb a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ nwb c;
    public final /* synthetic */ g2d d;
    public final /* synthetic */ ngc e;

    public /* synthetic */ a(mwb mwbVar, boolean[] zArr, nwb nwbVar, g2d g2dVar, ngc ngcVar) {
        this.a = mwbVar;
        this.b = zArr;
        this.c = nwbVar;
        this.d = g2dVar;
        this.e = ngcVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        mwb mwbVar = this.a;
        boolean[] zArr = this.b;
        nwb nwbVar = this.c;
        g2d g2dVar = this.d;
        ngc ngcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        nwb.a(mwbVar);
        if (zArr[0]) {
            return;
        }
        mwb d = nwb.d(nwbVar, "readHTML");
        String str = g2dVar.a;
        final hu0 hu0Var = new hu0(d, zArr, nwbVar, g2dVar, ngcVar, (byte) 9);
        if (inputStream == null) {
            hu0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = hl.X(context);
        if (X == null) {
            hu0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            hu0Var.a(null);
            return;
        }
        final xu8 xu8Var = new xu8(context, (byte) 23);
        ((ViewGroup) rootView).addView(xu8Var);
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
        webView.setWebViewClient(new b2d(g2dVar, inputStream));
        webView.setWebChromeClient(new c2d());
        xu8Var.addView(webView, rwe.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                hl.d3(new o0b(zArr2, webView, xu8Var, str2, hu0Var, (byte) 11));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
