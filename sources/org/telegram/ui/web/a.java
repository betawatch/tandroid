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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements qmc {
    public final /* synthetic */ p2c a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ q2c c;
    public final /* synthetic */ l8d d;
    public final /* synthetic */ qmc e;

    public /* synthetic */ a(p2c p2cVar, boolean[] zArr, q2c q2cVar, l8d l8dVar, qmc qmcVar) {
        this.a = p2cVar;
        this.b = zArr;
        this.c = q2cVar;
        this.d = l8dVar;
        this.e = qmcVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        p2c p2cVar = this.a;
        boolean[] zArr = this.b;
        q2c q2cVar = this.c;
        l8d l8dVar = this.d;
        qmc qmcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        q2c.a(p2cVar);
        if (zArr[0]) {
            return;
        }
        p2c d = q2c.d(q2cVar, "readHTML");
        String str = l8dVar.a;
        final qv0 qv0Var = new qv0(d, zArr, q2cVar, l8dVar, qmcVar, (byte) 9);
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
        final e09 e09Var = new e09(context, (byte) 23);
        ((ViewGroup) rootView).addView(e09Var);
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
        webView.setWebViewClient(new f8d(l8dVar, inputStream));
        webView.setWebChromeClient(new g8d());
        e09Var.addView(webView, x2f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                bm.f3(new k6b((Object) zArr2, (Object) webView, (Object) e09Var, (Object) str2, (Object) qv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
