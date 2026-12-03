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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements qic {
    public final /* synthetic */ myb a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ nyb c;
    public final /* synthetic */ j4d d;
    public final /* synthetic */ qic e;

    public /* synthetic */ a(myb mybVar, boolean[] zArr, nyb nybVar, j4d j4dVar, qic qicVar) {
        this.a = mybVar;
        this.b = zArr;
        this.c = nybVar;
        this.d = j4dVar;
        this.e = qicVar;
    }

    @Override // qic
    public final void a(Object obj) {
        myb mybVar = this.a;
        boolean[] zArr = this.b;
        nyb nybVar = this.c;
        j4d j4dVar = this.d;
        qic qicVar = this.e;
        InputStream inputStream = (InputStream) obj;
        nyb.a(mybVar);
        if (zArr[0]) {
            return;
        }
        myb d = nyb.d(nybVar, "readHTML");
        String str = j4dVar.a;
        final gv0 gv0Var = new gv0(d, zArr, nybVar, j4dVar, qicVar, (byte) 9);
        if (inputStream == null) {
            gv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = pl.X(context);
        if (X == null) {
            gv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            gv0Var.a(null);
            return;
        }
        final sw8 sw8Var = new sw8(context, (byte) 23);
        ((ViewGroup) rootView).addView(sw8Var);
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
        webView.setWebViewClient(new e4d(j4dVar, inputStream));
        webView.setWebChromeClient(new f4d());
        sw8Var.addView(webView, sye.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                pl.e3(new m2b(zArr2, webView, sw8Var, str2, gv0Var, (byte) 11));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
