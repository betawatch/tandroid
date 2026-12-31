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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements yjf {
    public final /* synthetic */ tze a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ uze c;
    public final /* synthetic */ x6g d;
    public final /* synthetic */ yjf e;

    public /* synthetic */ a(tze tzeVar, boolean[] zArr, uze uzeVar, x6g x6gVar, yjf yjfVar) {
        this.a = tzeVar;
        this.b = zArr;
        this.c = uzeVar;
        this.d = x6gVar;
        this.e = yjfVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        tze tzeVar = this.a;
        boolean[] zArr = this.b;
        uze uzeVar = this.c;
        x6g x6gVar = this.d;
        yjf yjfVar = this.e;
        InputStream inputStream = (InputStream) obj;
        uze.a(tzeVar);
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        tze d = uze.d(uzeVar, "readHTML");
        String str = x6gVar.a;
        final nv0 nv0Var = new nv0(d, zArr, uzeVar, x6gVar, yjfVar, (byte) 9);
        if (inputStream == null) {
            nv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = pm.X(context);
        if (X == null) {
            nv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            nv0Var.a(null);
            return;
        }
        final r6g r6gVar = new r6g(context, b);
        ((ViewGroup) rootView).addView(r6gVar);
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
        webView.setWebViewClient(new s6g(x6gVar, inputStream));
        webView.setWebChromeClient(new t6g());
        r6gVar.addView(webView, g2i.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                pm.h3(new iza(zArr2, webView, r6gVar, str2, nv0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
