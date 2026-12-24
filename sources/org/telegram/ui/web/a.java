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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements cqc {
    public final /* synthetic */ r5c a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ s5c c;
    public final /* synthetic */ dcd d;
    public final /* synthetic */ cqc e;

    public /* synthetic */ a(r5c r5cVar, boolean[] zArr, s5c s5cVar, dcd dcdVar, cqc cqcVar) {
        this.a = r5cVar;
        this.b = zArr;
        this.c = s5cVar;
        this.d = dcdVar;
        this.e = cqcVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        r5c r5cVar = this.a;
        boolean[] zArr = this.b;
        s5c s5cVar = this.c;
        dcd dcdVar = this.d;
        cqc cqcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        s5c.a(r5cVar);
        if (zArr[0]) {
            return;
        }
        r5c d = s5c.d(s5cVar, "readHTML");
        String str = dcdVar.a;
        final mv0 mv0Var = new mv0(d, zArr, s5cVar, dcdVar, cqcVar, (byte) 9);
        if (inputStream == null) {
            mv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = bm.X(context);
        if (X == null) {
            mv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            mv0Var.a(null);
            return;
        }
        final y19 y19Var = new y19(context, (byte) 23);
        ((ViewGroup) rootView).addView(y19Var);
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
        webView.setWebViewClient(new ybd(dcdVar, inputStream));
        webView.setWebChromeClient(new zbd());
        y19Var.addView(webView, o6f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                bm.g3(new y7b(zArr2, webView, y19Var, str2, mv0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
