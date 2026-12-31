// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class gw0 extends WebViewClient {
    public boolean a = true;
    public final fw0 b = new fw0(this, 0);
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ sw0 e;

    public gw0(sw0 sw0Var, boolean z, Context context) {
        this.e = sw0Var;
        this.c = z;
        this.d = context;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        u11 u11Var;
        boolean z2 = this.c;
        sw0 sw0Var = this.e;
        if (!z2 && ((u11Var = sw0Var.e) == null || !TextUtils.equals(u11Var.c, str))) {
            u11 u11Var2 = new u11();
            sw0Var.e = u11Var2;
            u11Var2.a = Utilities.c.nextLong();
            sw0Var.e.b = System.currentTimeMillis();
            sw0Var.e.c = ww0.r(sw0Var.getUrl());
            sw0Var.e.d = d7g.a(sw0Var);
            p4h.c(sw0Var.e);
        }
        sw0Var.b("doUpdateVisitedHistory " + str + " " + z);
        ww0 ww0Var = sw0Var.U;
        if (ww0Var != null) {
            ww0Var.G(!sw0Var.canGoBack(), !sw0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        ww0 ww0Var;
        sw0 sw0Var = this.e;
        sw0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !i8g.a("DOCUMENT_START_SCRIPT") && (ww0Var = sw0Var.U) != null) {
            boolean z2 = ww0.U0;
            if (ww0Var.o()) {
                sw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (z) {
            sw0Var.R = true;
            String z22 = pm.z2(null, R.raw.webview_app_ext);
            boolean z3 = n21.a;
            sw0Var.c(z22.replace("$DEBUG$", "true"));
        } else {
            sw0Var.R = true;
            String z23 = pm.z2(null, R.raw.webview_ext);
            boolean z4 = n21.a;
            sw0Var.c(z23.replace("$DEBUG$", "true"));
            sw0Var.c(pm.z2(null, R.raw.webview_share));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        ww0 ww0Var;
        sw0 sw0Var = this.e;
        sw0Var.b = true;
        sw0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !i8g.a("DOCUMENT_START_SCRIPT") && (ww0Var = sw0Var.U) != null) {
            boolean z2 = ww0.U0;
            if (ww0Var.o()) {
                sw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        ww0 ww0Var2 = sw0Var.U;
        if (ww0Var2 != null) {
            ww0Var2.S(str, true);
        } else {
            sw0Var.b("onPageFinished: no container");
        }
        if (z) {
            sw0Var.R = true;
            String z22 = pm.z2(null, R.raw.webview_app_ext);
            boolean z3 = n21.a;
            sw0Var.c(z22.replace("$DEBUG$", "true"));
        } else {
            sw0Var.R = true;
            String z23 = pm.z2(null, R.raw.webview_ext);
            boolean z4 = n21.a;
            sw0Var.c(z23.replace("$DEBUG$", "true"));
            sw0Var.c(pm.z2(null, R.raw.webview_share));
        }
        sw0Var.e();
        ww0 ww0Var3 = sw0Var.U;
        if (ww0Var3 != null) {
            if (!sw0Var.I) {
                sw0Var.getUrl();
            }
            ww0Var3.G(!sw0Var.canGoBack(), !sw0Var.canGoForward());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r0.T0 == null) goto L11;
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        String str2;
        ww0 ww0Var;
        boolean z = this.c;
        sw0 sw0Var = this.e;
        if (z && (ww0Var = sw0Var.U) != null) {
            ww0Var.w0++;
        }
        ww0 ww0Var2 = sw0Var.U;
        if (ww0Var2 != null) {
            boolean z2 = ww0.U0;
        }
        sw0Var.getSettings().setMediaPlaybackRequiresUserGesture(true);
        sy0 sy0Var = sw0Var.J;
        if (sy0Var != null) {
            sy0Var.dismiss();
            sw0Var.J = null;
        }
        sw0Var.e = null;
        sw0Var.r = null;
        sw0Var.s = false;
        sw0Var.w = false;
        sw0Var.Q = false;
        sw0Var.b("onPageStarted " + str);
        if (sw0Var.U != null && sw0Var.h && ((str2 = sw0Var.n) == null || !TextUtils.equals(str2, str))) {
            pm.i3(this.b, 40L);
        }
        ww0 ww0Var3 = sw0Var.U;
        if (ww0Var3 != null) {
            ww0Var3.G(!sw0Var.canGoBack(), !sw0Var.canGoForward());
        }
        super.onPageStarted(webView, str, bitmap);
        sw0Var.R = false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String str = "onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription());
        sw0 sw0Var = this.e;
        sw0Var.b(str);
        if (sw0Var.U != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            pm.r(this.b);
            sw0Var.r = null;
            sw0Var.s = false;
            sw0Var.w = false;
            sw0Var.Q = false;
            sw0Var.N = false;
            sw0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? sw0Var.getUrl() : webResourceRequest.getUrl().toString();
            ww0 ww0Var = sw0Var.U;
            sw0Var.O = null;
            ww0Var.F();
            ww0 ww0Var2 = sw0Var.U;
            sw0Var.S = null;
            ww0Var2.getClass();
            ww0 ww0Var3 = sw0Var.U;
            sw0Var.h = true;
            webResourceError.getErrorCode();
            ww0Var3.B(true, webResourceError.getDescription() != null ? webResourceError.getDescription().toString() : null);
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        StringBuilder sb = new StringBuilder("onReceivedHttpError: statusCode=");
        sb.append(webResourceResponse == null ? null : Integer.valueOf(webResourceResponse.getStatusCode()));
        sb.append(" request=");
        sb.append(webResourceRequest == null ? null : webResourceRequest.getUrl());
        String sb2 = sb.toString();
        sw0 sw0Var = this.e;
        sw0Var.b(sb2);
        if (sw0Var.U != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                pm.r(this.b);
                sw0Var.r = null;
                sw0Var.s = false;
                sw0Var.w = false;
                sw0Var.Q = false;
                sw0Var.N = false;
                sw0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? sw0Var.getUrl() : webResourceRequest.getUrl().toString();
                ww0 ww0Var = sw0Var.U;
                sw0Var.O = null;
                ww0Var.F();
                ww0 ww0Var2 = sw0Var.U;
                sw0Var.S = null;
                ww0Var2.getClass();
                ww0 ww0Var3 = sw0Var.U;
                sw0Var.h = true;
                webResourceResponse.getStatusCode();
                ww0Var3.B(true, webResourceResponse.getReasonPhrase());
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        StringBuilder sb = new StringBuilder("onReceivedSslError: error=");
        sb.append(sslError);
        sb.append(" url=");
        sb.append(sslError == null ? null : sslError.getUrl());
        this.e.b(sb.toString());
        sslErrorHandler.cancel();
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        sw0 sw0Var = this.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            sw0Var.b(sb.toString());
        } else {
            sw0Var.b("onRenderProcessGone");
        }
        try {
            if (!pm.O1(sw0Var.getContext())) {
                return true;
            }
            Context context = sw0Var.getContext();
            ww0 ww0Var = sw0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ww0Var == null ? null : ww0Var.e, context);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = rf6.M0(2131752027, null);
            bfVar.X = pm.S2(rf6.M0(2131752028, null), -1, 0, new fw0(this, (byte) 2), null);
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            bfVar.setOnDismissListener(new n1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            qe4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        HttpURLConnection httpURLConnection;
        StringBuilder sb = new StringBuilder("shouldInterceptRequest ");
        HttpURLConnection httpURLConnection2 = null;
        sb.append(webResourceRequest == null ? null : webResourceRequest.getUrl());
        String sb2 = sb.toString();
        sw0 sw0Var = this.e;
        sw0Var.b(sb2);
        if (webResourceRequest != null && ww0.n(webResourceRequest.getUrl())) {
            sw0Var.b("proxying ton");
            this.a = false;
            return ww0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && sw0Var.f != null && this.a) {
            byte b = 1;
            try {
                httpURLConnection = (HttpURLConnection) new URL(webResourceRequest.getUrl().toString()).openConnection();
            } catch (Exception e) {
                e = e;
            }
            try {
                httpURLConnection.setRequestMethod(webResourceRequest.getMethod());
                if (webResourceRequest.getRequestHeaders() != null) {
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.connect();
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                    String key = entry2.getKey();
                    if (key != null) {
                        hashMap.put(key, TextUtils.join(", ", entry2.getValue()));
                        if (!sw0Var.I && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    sw0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    sw0Var.I = true;
                                    pm.h3(new fw0(this, b));
                                    break;
                                }
                            }
                        }
                    }
                }
                String contentType = httpURLConnection.getContentType();
                String contentEncoding = httpURLConnection.getContentEncoding();
                if (contentType.indexOf("; ") >= 0) {
                    String[] split = contentType.split("; ");
                    if (!TextUtils.isEmpty(split[0])) {
                        contentType = split[0];
                    }
                    for (int i = 1; i < split.length; i++) {
                        if (split[i].startsWith("charset=")) {
                            contentEncoding = split[i].substring(8);
                        }
                    }
                }
                this.a = false;
                return new WebResourceResponse(contentType, contentEncoding, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), hashMap, httpURLConnection.getInputStream());
            } catch (Exception e2) {
                e = e2;
                httpURLConnection2 = httpURLConnection;
                qe4.g(e, true);
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                this.a = false;
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
        }
        this.a = false;
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        aw0 aw0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            sw0 sw0Var = this.e;
            if (startsWith) {
                if (sw0Var.f != null) {
                    aw0 aw0Var2 = sw0Var.U.c;
                    if (aw0Var2 != null) {
                        aw0Var2.z();
                    } else {
                        Runnable runnable = sw0Var.b0;
                        if (runnable != null) {
                            runnable.run();
                            sw0Var.b0 = null;
                        }
                    }
                }
                j4h.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (j4h.n(context, str, true)) {
                    sw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!sw0Var.b && !sw0Var.canGoBack()) {
                        aw0 aw0Var3 = sw0Var.U.c;
                        if (aw0Var3 != null) {
                            aw0Var3.z();
                            return true;
                        }
                        Runnable runnable2 = sw0Var.b0;
                        if (runnable2 != null) {
                            runnable2.run();
                            sw0Var.b0 = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            sw0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    sw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    j4h.r(sw0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (sw0Var.U == null || !j4h.g(parse, false, null)) {
                if (parse != null) {
                    parse.toString();
                }
                sw0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
                return false;
            }
            if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                if (gg7.w1(sw0Var.U.Q).P3 != null && gg7.w1(sw0Var.U.Q).P3.contains(parse.getScheme())) {
                    ww0 ww0Var = sw0Var.U;
                    if (sw0Var.f != null) {
                        aw0 aw0Var4 = ww0Var.c;
                        if (aw0Var4 != null) {
                            aw0Var4.z();
                        } else {
                            Runnable runnable3 = sw0Var.b0;
                            if (runnable3 != null) {
                                runnable3.run();
                                sw0Var.b0 = null;
                            }
                        }
                        ww0 ww0Var2 = sw0Var.f.U;
                        if (ww0Var2 != null && (aw0Var = ww0Var2.c) != null) {
                            aw0Var.e();
                        }
                    }
                    ww0Var.E(parse, null, !ww0Var.s0, false, false);
                }
                sw0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
                return true;
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.e.b("onReceivedError: " + i + " " + str + " url=" + str2);
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        sw0 sw0Var = this.e;
        sw0Var.b("shouldInterceptRequest " + str);
        boolean z = ww0.U0;
        if (str != null && ww0.n(Uri.parse(str))) {
            sw0Var.b("proxying ton");
            return ww0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
