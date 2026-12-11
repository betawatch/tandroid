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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements xkc {
    public final /* synthetic */ y0c a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ z0c c;
    public final /* synthetic */ p6d d;
    public final /* synthetic */ xkc e;

    public /* synthetic */ a(y0c y0cVar, boolean[] zArr, z0c z0cVar, p6d p6dVar, xkc xkcVar) {
        this.a = y0cVar;
        this.b = zArr;
        this.c = z0cVar;
        this.d = p6dVar;
        this.e = xkcVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        y0c y0cVar = this.a;
        boolean[] zArr = this.b;
        z0c z0cVar = this.c;
        p6d p6dVar = this.d;
        xkc xkcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        z0c.a(y0cVar);
        if (zArr[0]) {
            return;
        }
        y0c d = z0c.d(z0cVar, "readHTML");
        String str = p6dVar.a;
        final qv0 qv0Var = new qv0(d, zArr, z0cVar, p6dVar, xkcVar, (byte) 9);
        if (inputStream == null) {
            qv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = am.X(context);
        if (X == null) {
            qv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            qv0Var.a(null);
            return;
        }
        final dz8 dz8Var = new dz8(context, (byte) 23);
        ((ViewGroup) rootView).addView(dz8Var);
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
        webView.setWebViewClient(new j6d(p6dVar, inputStream));
        webView.setWebChromeClient(new k6d());
        dz8Var.addView(webView, b1f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                am.f3(new y4b((Object) zArr2, (Object) webView, (Object) dz8Var, (Object) str2, (Object) qv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
