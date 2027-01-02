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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements xjf {
    public final /* synthetic */ xze a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ yze c;
    public final /* synthetic */ t6g d;
    public final /* synthetic */ xjf e;

    public /* synthetic */ a(xze xzeVar, boolean[] zArr, yze yzeVar, t6g t6gVar, xjf xjfVar) {
        this.a = xzeVar;
        this.b = zArr;
        this.c = yzeVar;
        this.d = t6gVar;
        this.e = xjfVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        xze xzeVar = this.a;
        boolean[] zArr = this.b;
        yze yzeVar = this.c;
        t6g t6gVar = this.d;
        xjf xjfVar = this.e;
        InputStream inputStream = (InputStream) obj;
        yze.a(xzeVar);
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        xze d = yze.d(yzeVar, "readHTML");
        String str = t6gVar.a;
        final jv0 jv0Var = new jv0(d, zArr, yzeVar, t6gVar, xjfVar, (byte) 9);
        if (inputStream == null) {
            jv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = pm.X(context);
        if (X == null) {
            jv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            jv0Var.a(null);
            return;
        }
        final n6g n6gVar = new n6g(context, b);
        ((ViewGroup) rootView).addView(n6gVar);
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
        webView.setWebViewClient(new o6g(t6gVar, inputStream));
        webView.setWebChromeClient(new p6g());
        n6gVar.addView(webView, f2i.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                pm.h3(new jua(zArr2, webView, n6gVar, str2, jv0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
