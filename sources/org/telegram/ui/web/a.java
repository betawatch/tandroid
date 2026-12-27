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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements ege {
    public final /* synthetic */ gvd a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ hvd c;
    public final /* synthetic */ k3f d;
    public final /* synthetic */ ege e;

    public /* synthetic */ a(gvd gvdVar, boolean[] zArr, hvd hvdVar, k3f k3fVar, ege egeVar) {
        this.a = gvdVar;
        this.b = zArr;
        this.c = hvdVar;
        this.d = k3fVar;
        this.e = egeVar;
    }

    @Override // ege
    public final void a(Object obj) {
        gvd gvdVar = this.a;
        boolean[] zArr = this.b;
        hvd hvdVar = this.c;
        k3f k3fVar = this.d;
        ege egeVar = this.e;
        InputStream inputStream = (InputStream) obj;
        hvd.a(gvdVar);
        if (zArr[0]) {
            return;
        }
        gvd d = hvd.d(hvdVar, "readHTML");
        String str = k3fVar.a;
        final yw0 yw0Var = new yw0(d, zArr, hvdVar, k3fVar, egeVar, (byte) 9);
        if (inputStream == null) {
            yw0Var.a(null);
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = an.X(context);
        if (X == null) {
            yw0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            yw0Var.a(null);
            return;
        }
        final l69 l69Var = new l69(context, (byte) 24);
        ((ViewGroup) rootView).addView(l69Var);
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
        webView.setWebViewClient(new e3f(k3fVar, inputStream));
        webView.setWebChromeClient(new f3f());
        l69Var.addView(webView, hyg.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                an.h3(new qeb(zArr2, webView, l69Var, str2, yw0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
