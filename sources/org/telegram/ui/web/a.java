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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements mkc {
    public final /* synthetic */ j0c a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ k0c c;
    public final /* synthetic */ f6d d;
    public final /* synthetic */ mkc e;

    public /* synthetic */ a(j0c j0cVar, boolean[] zArr, k0c k0cVar, f6d f6dVar, mkc mkcVar) {
        this.a = j0cVar;
        this.b = zArr;
        this.c = k0cVar;
        this.d = f6dVar;
        this.e = mkcVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        j0c j0cVar = this.a;
        boolean[] zArr = this.b;
        k0c k0cVar = this.c;
        f6d f6dVar = this.d;
        mkc mkcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        k0c.a(j0cVar);
        if (zArr[0]) {
            return;
        }
        j0c d = k0c.d(k0cVar, "readHTML");
        String str = f6dVar.a;
        final lv0 lv0Var = new lv0(d, zArr, k0cVar, f6dVar, mkcVar, (byte) 9);
        if (inputStream == null) {
            lv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = ul.X(context);
        if (X == null) {
            lv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            lv0Var.a(null);
            return;
        }
        final gy8 gy8Var = new gy8(context, (byte) 23);
        ((ViewGroup) rootView).addView(gy8Var);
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
        webView.setWebViewClient(new a6d(f6dVar, inputStream));
        webView.setWebChromeClient(new b6d());
        gy8Var.addView(webView, n0f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                ul.e3(new h4b((Object) zArr2, (Object) webView, (Object) gy8Var, (Object) str2, (Object) lv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
