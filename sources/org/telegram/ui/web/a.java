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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements zmc {
    public final /* synthetic */ z2c a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ a3c c;
    public final /* synthetic */ w8d d;
    public final /* synthetic */ zmc e;

    public /* synthetic */ a(z2c z2cVar, boolean[] zArr, a3c a3cVar, w8d w8dVar, zmc zmcVar) {
        this.a = z2cVar;
        this.b = zArr;
        this.c = a3cVar;
        this.d = w8dVar;
        this.e = zmcVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        z2c z2cVar = this.a;
        boolean[] zArr = this.b;
        a3c a3cVar = this.c;
        w8d w8dVar = this.d;
        zmc zmcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        a3c.a(z2cVar);
        if (zArr[0]) {
            return;
        }
        z2c d = a3c.d(a3cVar, "readHTML");
        String str = w8dVar.a;
        final qv0 qv0Var = new qv0(d, zArr, a3cVar, w8dVar, zmcVar, (byte) 9);
        if (inputStream == null) {
            qv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = bm.X(context);
        if (X == null) {
            qv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            qv0Var.a(null);
            return;
        }
        final k09 k09Var = new k09(context, (byte) 23);
        ((ViewGroup) rootView).addView(k09Var);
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
        webView.setWebViewClient(new r8d(w8dVar, inputStream));
        webView.setWebChromeClient(new s8d());
        k09Var.addView(webView, j3f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                bm.f3(new o6b((Object) zArr2, (Object) webView, (Object) k09Var, (Object) str2, (Object) qv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
