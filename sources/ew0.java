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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ew0 extends WebViewClient {
    public boolean a = true;
    public final dw0 b = new dw0(this, 0);
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ qw0 e;

    public ew0(qw0 qw0Var, boolean z, Context context) {
        this.e = qw0Var;
        this.c = z;
        this.d = context;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        r11 r11Var;
        boolean z2 = this.c;
        qw0 qw0Var = this.e;
        if (!z2 && ((r11Var = qw0Var.e) == null || !TextUtils.equals(r11Var.c, str))) {
            r11 r11Var2 = new r11();
            qw0Var.e = r11Var2;
            r11Var2.a = Utilities.c.nextLong();
            qw0Var.e.b = System.currentTimeMillis();
            qw0Var.e.c = uw0.r(qw0Var.getUrl());
            qw0Var.e.d = k6d.a(qw0Var);
            s2e.c(qw0Var.e);
        }
        qw0Var.b("doUpdateVisitedHistory " + str + " " + z);
        uw0 uw0Var = qw0Var.R;
        if (uw0Var != null) {
            uw0Var.G(!qw0Var.canGoBack(), !qw0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        uw0 uw0Var;
        qw0 qw0Var = this.e;
        qw0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !p7d.a("DOCUMENT_START_SCRIPT") && (uw0Var = qw0Var.R) != null) {
            boolean z2 = uw0.R0;
            if (uw0Var.o()) {
                qw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (z) {
            qw0Var.O = true;
            String x2 = ul.x2(null, R.raw.webview_app_ext);
            boolean z3 = j21.a;
            qw0Var.c(x2.replace("$DEBUG$", "true"));
        } else {
            qw0Var.O = true;
            String x22 = ul.x2(null, R.raw.webview_ext);
            boolean z4 = j21.a;
            qw0Var.c(x22.replace("$DEBUG$", "true"));
            qw0Var.c(ul.x2(null, R.raw.webview_share));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        uw0 uw0Var;
        qw0 qw0Var = this.e;
        qw0Var.b = true;
        qw0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !p7d.a("DOCUMENT_START_SCRIPT") && (uw0Var = qw0Var.R) != null) {
            boolean z2 = uw0.R0;
            if (uw0Var.o()) {
                qw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        uw0 uw0Var2 = qw0Var.R;
        if (uw0Var2 != null) {
            uw0Var2.S(str, true);
        } else {
            qw0Var.b("onPageFinished: no container");
        }
        if (z) {
            qw0Var.O = true;
            String x2 = ul.x2(null, R.raw.webview_app_ext);
            boolean z3 = j21.a;
            qw0Var.c(x2.replace("$DEBUG$", "true"));
        } else {
            qw0Var.O = true;
            String x22 = ul.x2(null, R.raw.webview_ext);
            boolean z4 = j21.a;
            qw0Var.c(x22.replace("$DEBUG$", "true"));
            qw0Var.c(ul.x2(null, R.raw.webview_share));
        }
        qw0Var.e();
        uw0 uw0Var3 = qw0Var.R;
        if (uw0Var3 != null) {
            if (!qw0Var.F) {
                qw0Var.getUrl();
            }
            uw0Var3.G(!qw0Var.canGoBack(), !qw0Var.canGoForward());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r0.Q0 == null) goto L11;
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        String str2;
        uw0 uw0Var;
        boolean z = this.c;
        qw0 qw0Var = this.e;
        if (z && (uw0Var = qw0Var.R) != null) {
            uw0Var.t0++;
        }
        uw0 uw0Var2 = qw0Var.R;
        if (uw0Var2 != null) {
            boolean z2 = uw0.R0;
        }
        qw0Var.getSettings().setMediaPlaybackRequiresUserGesture(true);
        qy0 qy0Var = qw0Var.G;
        if (qy0Var != null) {
            qy0Var.dismiss();
            qw0Var.G = null;
        }
        qw0Var.e = null;
        qw0Var.r = null;
        qw0Var.s = false;
        qw0Var.w = false;
        qw0Var.N = false;
        qw0Var.b("onPageStarted " + str);
        if (qw0Var.R != null && qw0Var.h && ((str2 = qw0Var.n) == null || !TextUtils.equals(str2, str))) {
            ul.f3(this.b, 40L);
        }
        uw0 uw0Var3 = qw0Var.R;
        if (uw0Var3 != null) {
            uw0Var3.G(!qw0Var.canGoBack(), !qw0Var.canGoForward());
        }
        super.onPageStarted(webView, str, bitmap);
        qw0Var.O = false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String str = "onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription());
        qw0 qw0Var = this.e;
        qw0Var.b(str);
        if (qw0Var.R != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            ul.r(this.b);
            qw0Var.r = null;
            qw0Var.s = false;
            qw0Var.w = false;
            qw0Var.N = false;
            qw0Var.K = false;
            qw0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? qw0Var.getUrl() : webResourceRequest.getUrl().toString();
            uw0 uw0Var = qw0Var.R;
            qw0Var.L = null;
            uw0Var.F();
            uw0 uw0Var2 = qw0Var.R;
            qw0Var.P = null;
            uw0Var2.getClass();
            uw0 uw0Var3 = qw0Var.R;
            qw0Var.h = true;
            webResourceError.getErrorCode();
            uw0Var3.B(true, webResourceError.getDescription() != null ? webResourceError.getDescription().toString() : null);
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
        qw0 qw0Var = this.e;
        qw0Var.b(sb2);
        if (qw0Var.R != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                ul.r(this.b);
                qw0Var.r = null;
                qw0Var.s = false;
                qw0Var.w = false;
                qw0Var.N = false;
                qw0Var.K = false;
                qw0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? qw0Var.getUrl() : webResourceRequest.getUrl().toString();
                uw0 uw0Var = qw0Var.R;
                qw0Var.L = null;
                uw0Var.F();
                uw0 uw0Var2 = qw0Var.R;
                qw0Var.P = null;
                uw0Var2.getClass();
                uw0 uw0Var3 = qw0Var.R;
                qw0Var.h = true;
                webResourceResponse.getStatusCode();
                uw0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        qw0 qw0Var = this.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            qw0Var.b(sb.toString());
        } else {
            qw0Var.b("onRenderProcessGone");
        }
        try {
            if (!ul.M1(qw0Var.getContext())) {
                return true;
            }
            Context context = qw0Var.getContext();
            uw0 uw0Var = qw0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uw0Var == null ? null : uw0Var.e, context);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = fg6.M0(2131752062, null);
            wdVar.U = ul.P2(fg6.M0(2131752063, null), -1, 0, new dw0(this, (byte) 2), null);
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            wdVar.setOnDismissListener(new o1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            if4.g(e, true);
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
        qw0 qw0Var = this.e;
        qw0Var.b(sb2);
        if (webResourceRequest != null && uw0.n(webResourceRequest.getUrl())) {
            qw0Var.b("proxying ton");
            this.a = false;
            return uw0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && qw0Var.f != null && this.a) {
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
                        if (!qw0Var.F && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    qw0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    qw0Var.F = true;
                                    ul.e3(new dw0(this, b));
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
                if4.g(e, true);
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
        yv0 yv0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            qw0 qw0Var = this.e;
            if (startsWith) {
                if (qw0Var.f != null) {
                    yv0 yv0Var2 = qw0Var.R.c;
                    if (yv0Var2 != null) {
                        yv0Var2.j();
                    } else {
                        Runnable runnable = qw0Var.V;
                        if (runnable != null) {
                            runnable.run();
                            qw0Var.V = null;
                        }
                    }
                }
                q11.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (q11.n(context, str, true)) {
                    qw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!qw0Var.b && !qw0Var.canGoBack()) {
                        yv0 yv0Var3 = qw0Var.R.c;
                        if (yv0Var3 != null) {
                            yv0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = qw0Var.V;
                        if (runnable2 != null) {
                            runnable2.run();
                            qw0Var.V = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            qw0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    qw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    q11.r(qw0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (qw0Var.R == null || !q11.g(parse, false, null)) {
                if (parse != null) {
                    parse.toString();
                }
                qw0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
                return false;
            }
            if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                if (qh7.s1(qw0Var.R.N).M3 != null && qh7.s1(qw0Var.R.N).M3.contains(parse.getScheme())) {
                    uw0 uw0Var = qw0Var.R;
                    if (qw0Var.f != null) {
                        yv0 yv0Var4 = uw0Var.c;
                        if (yv0Var4 != null) {
                            yv0Var4.j();
                        } else {
                            Runnable runnable3 = qw0Var.V;
                            if (runnable3 != null) {
                                runnable3.run();
                                qw0Var.V = null;
                            }
                        }
                        uw0 uw0Var2 = qw0Var.f.R;
                        if (uw0Var2 != null && (yv0Var = uw0Var2.c) != null) {
                            yv0Var.b();
                        }
                    }
                    uw0Var.E(parse, null, !uw0Var.p0, false, false);
                }
                qw0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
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
        qw0 qw0Var = this.e;
        qw0Var.b("shouldInterceptRequest " + str);
        boolean z = uw0.R0;
        if (str != null && uw0.n(Uri.parse(str))) {
            qw0Var.b("proxying ton");
            return uw0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
