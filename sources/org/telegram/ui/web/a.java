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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements xmc {
    public final /* synthetic */ x2c a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ y2c c;
    public final /* synthetic */ u8d d;
    public final /* synthetic */ xmc e;

    public /* synthetic */ a(x2c x2cVar, boolean[] zArr, y2c y2cVar, u8d u8dVar, xmc xmcVar) {
        this.a = x2cVar;
        this.b = zArr;
        this.c = y2cVar;
        this.d = u8dVar;
        this.e = xmcVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        x2c x2cVar = this.a;
        boolean[] zArr = this.b;
        y2c y2cVar = this.c;
        u8d u8dVar = this.d;
        xmc xmcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        y2c.a(x2cVar);
        if (zArr[0]) {
            return;
        }
        x2c d = y2c.d(y2cVar, "readHTML");
        String str = u8dVar.a;
        final qv0 qv0Var = new qv0(d, zArr, y2cVar, u8dVar, xmcVar, (byte) 9);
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
        final j09 j09Var = new j09(context, (byte) 23);
        ((ViewGroup) rootView).addView(j09Var);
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
        webView.setWebViewClient(new o8d(u8dVar, inputStream));
        webView.setWebChromeClient(new p8d());
        j09Var.addView(webView, h3f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                bm.f3(new n6b((Object) zArr2, (Object) webView, (Object) j09Var, (Object) str2, (Object) qv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
