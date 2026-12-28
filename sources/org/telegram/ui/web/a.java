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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements d8f {
    public final /* synthetic */ vne a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ wne c;
    public final /* synthetic */ jvf d;
    public final /* synthetic */ d8f e;

    public /* synthetic */ a(vne vneVar, boolean[] zArr, wne wneVar, jvf jvfVar, d8f d8fVar) {
        this.a = vneVar;
        this.b = zArr;
        this.c = wneVar;
        this.d = jvfVar;
        this.e = d8fVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        vne vneVar = this.a;
        boolean[] zArr = this.b;
        wne wneVar = this.c;
        jvf jvfVar = this.d;
        d8f d8fVar = this.e;
        InputStream inputStream = (InputStream) obj;
        wne.a(vneVar);
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        vne d = wne.d(wneVar, "readHTML");
        String str = jvfVar.a;
        final yv0 yv0Var = new yv0(d, zArr, wneVar, jvfVar, d8fVar, (byte) 9);
        if (inputStream == null) {
            yv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = nm.X(context);
        if (X == null) {
            yv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            yv0Var.a(null);
            return;
        }
        final cvf cvfVar = new cvf(context, b);
        ((ViewGroup) rootView).addView(cvfVar);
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
        webView.setWebViewClient(new dvf(jvfVar, inputStream));
        webView.setWebChromeClient(new evf());
        cvfVar.addView(webView, nqh.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                nm.h3(new n4b(zArr2, webView, cvfVar, str2, yv0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
