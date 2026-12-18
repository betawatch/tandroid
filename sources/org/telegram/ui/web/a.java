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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements yvc {
    public final /* synthetic */ kbc a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ lbc c;
    public final /* synthetic */ fjd d;
    public final /* synthetic */ yvc e;

    public /* synthetic */ a(kbc kbcVar, boolean[] zArr, lbc lbcVar, fjd fjdVar, yvc yvcVar) {
        this.a = kbcVar;
        this.b = zArr;
        this.c = lbcVar;
        this.d = fjdVar;
        this.e = yvcVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        kbc kbcVar = this.a;
        boolean[] zArr = this.b;
        lbc lbcVar = this.c;
        fjd fjdVar = this.d;
        yvc yvcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        lbc.a(kbcVar);
        if (zArr[0]) {
            return;
        }
        kbc d = lbc.d(lbcVar, "readHTML");
        String str = fjdVar.a;
        final ew0 ew0Var = new ew0(d, zArr, lbcVar, fjdVar, yvcVar, (byte) 9);
        if (inputStream == null) {
            ew0Var.a(null);
            return;
        }
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = cm.X(context);
        if (X == null) {
            ew0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            ew0Var.a(null);
            return;
        }
        final d79 d79Var = new d79(context, (byte) 23);
        ((ViewGroup) rootView).addView(d79Var);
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
        webView.setWebViewClient(new zid(fjdVar, inputStream));
        webView.setWebChromeClient(new ajd());
        d79Var.addView(webView, zdf.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                cm.f3(new keb((Object) zArr2, (Object) webView, (Object) d79Var, (Object) str2, (Object) ew0Var, (byte) 13));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
