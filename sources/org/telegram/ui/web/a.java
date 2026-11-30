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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements gfc {
    public final /* synthetic */ fvb a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ gvb c;
    public final /* synthetic */ o0d d;
    public final /* synthetic */ gfc e;

    public /* synthetic */ a(fvb fvbVar, boolean[] zArr, gvb gvbVar, o0d o0dVar, gfc gfcVar) {
        this.a = fvbVar;
        this.b = zArr;
        this.c = gvbVar;
        this.d = o0dVar;
        this.e = gfcVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        fvb fvbVar = this.a;
        boolean[] zArr = this.b;
        gvb gvbVar = this.c;
        o0d o0dVar = this.d;
        gfc gfcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        gvb.a(fvbVar);
        if (zArr[0]) {
            return;
        }
        fvb d = gvb.d(gvbVar, "readHTML");
        String str = o0dVar.a;
        final hu0 hu0Var = new hu0(d, zArr, gvbVar, o0dVar, gfcVar, (byte) 9);
        if (inputStream == null) {
            hu0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = gl.X(context);
        if (X == null) {
            hu0Var.a(null);
            return;
        }
        View rootView = X.findViewById(R.id.content).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            hu0Var.a(null);
            return;
        }
        final ot8 ot8Var = new ot8(context, (byte) 23);
        ((ViewGroup) rootView).addView(ot8Var);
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
        webView.setWebViewClient(new j0d(o0dVar, inputStream));
        webView.setWebChromeClient(new k0d());
        ot8Var.addView(webView, que.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() { // from class: org.telegram.ui.web.WebInstantView$4
            @JavascriptInterface
            public void done(String str2) {
                gl.d3(new hza(zArr2, webView, ot8Var, str2, hu0Var, (byte) 11));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
