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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements qic {
    public final /* synthetic */ nyb a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ oyb c;
    public final /* synthetic */ j4d d;
    public final /* synthetic */ qic e;

    public /* synthetic */ a(nyb nybVar, boolean[] zArr, oyb oybVar, j4d j4dVar, qic qicVar) {
        this.a = nybVar;
        this.b = zArr;
        this.c = oybVar;
        this.d = j4dVar;
        this.e = qicVar;
    }

    @Override // qic
    public final void a(Object obj) {
        nyb nybVar = this.a;
        boolean[] zArr = this.b;
        oyb oybVar = this.c;
        j4d j4dVar = this.d;
        qic qicVar = this.e;
        InputStream inputStream = (InputStream) obj;
        oyb.a(nybVar);
        if (zArr[0]) {
            return;
        }
        nyb d = oyb.d(oybVar, "readHTML");
        String str = j4dVar.a;
        final fv0 fv0Var = new fv0(d, zArr, oybVar, j4dVar, qicVar, (byte) 9);
        if (inputStream == null) {
            fv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = ol.X(context);
        if (X == null) {
            fv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            fv0Var.a(null);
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
        sw8Var.addView(webView, tye.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                ol.d3(new m2b(zArr2, webView, sw8Var, str2, fv0Var, (byte) 11));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
