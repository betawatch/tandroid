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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        t11 t11Var;
        boolean z2 = this.c;
        qw0 qw0Var = this.e;
        if (!z2 && ((t11Var = qw0Var.e) == null || !TextUtils.equals(t11Var.c, str))) {
            t11 t11Var2 = new t11();
            qw0Var.e = t11Var2;
            t11Var2.a = Utilities.c.nextLong();
            qw0Var.e.b = System.currentTimeMillis();
            qw0Var.e.c = vw0.r(qw0Var.getUrl());
            qw0Var.e.d = icd.a(qw0Var);
            g8e.c(qw0Var.e);
        }
        qw0Var.b("doUpdateVisitedHistory " + str + " " + z);
        vw0 vw0Var = qw0Var.R;
        if (vw0Var != null) {
            vw0Var.G(!qw0Var.canGoBack(), !qw0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        vw0 vw0Var;
        qw0 qw0Var = this.e;
        qw0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !ndd.a("DOCUMENT_START_SCRIPT") && (vw0Var = qw0Var.R) != null) {
            boolean z2 = vw0.R0;
            if (vw0Var.o()) {
                qw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (z) {
            qw0Var.O = true;
            String z22 = bm.z2(null, R.raw.webview_app_ext);
            boolean z3 = l21.a;
            qw0Var.c(z22.replace("$DEBUG$", "true"));
        } else {
            qw0Var.O = true;
            String z23 = bm.z2(null, R.raw.webview_ext);
            boolean z4 = l21.a;
            qw0Var.c(z23.replace("$DEBUG$", "true"));
            qw0Var.c(bm.z2(null, R.raw.webview_share));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        vw0 vw0Var;
        qw0 qw0Var = this.e;
        qw0Var.b = true;
        qw0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !ndd.a("DOCUMENT_START_SCRIPT") && (vw0Var = qw0Var.R) != null) {
            boolean z2 = vw0.R0;
            if (vw0Var.o()) {
                qw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        vw0 vw0Var2 = qw0Var.R;
        if (vw0Var2 != null) {
            vw0Var2.S(str, true);
        } else {
            qw0Var.b("onPageFinished: no container");
        }
        if (z) {
            qw0Var.O = true;
            String z22 = bm.z2(null, R.raw.webview_app_ext);
            boolean z3 = l21.a;
            qw0Var.c(z22.replace("$DEBUG$", "true"));
        } else {
            qw0Var.O = true;
            String z23 = bm.z2(null, R.raw.webview_ext);
            boolean z4 = l21.a;
            qw0Var.c(z23.replace("$DEBUG$", "true"));
            qw0Var.c(bm.z2(null, R.raw.webview_share));
        }
        qw0Var.e();
        vw0 vw0Var3 = qw0Var.R;
        if (vw0Var3 != null) {
            if (!qw0Var.F) {
                qw0Var.getUrl();
            }
            vw0Var3.G(!qw0Var.canGoBack(), !qw0Var.canGoForward());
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
        vw0 vw0Var;
        boolean z = this.c;
        qw0 qw0Var = this.e;
        if (z && (vw0Var = qw0Var.R) != null) {
            vw0Var.t0++;
        }
        vw0 vw0Var2 = qw0Var.R;
        if (vw0Var2 != null) {
            boolean z2 = vw0.R0;
        }
        qw0Var.getSettings().setMediaPlaybackRequiresUserGesture(true);
        ry0 ry0Var = qw0Var.G;
        if (ry0Var != null) {
            ry0Var.dismiss();
            qw0Var.G = null;
        }
        qw0Var.e = null;
        qw0Var.r = null;
        qw0Var.s = false;
        qw0Var.w = false;
        qw0Var.N = false;
        qw0Var.b("onPageStarted " + str);
        if (qw0Var.R != null && qw0Var.h && ((str2 = qw0Var.n) == null || !TextUtils.equals(str2, str))) {
            bm.h3(this.b, 40L);
        }
        vw0 vw0Var3 = qw0Var.R;
        if (vw0Var3 != null) {
            vw0Var3.G(!qw0Var.canGoBack(), !qw0Var.canGoForward());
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
            bm.r(this.b);
            qw0Var.r = null;
            qw0Var.s = false;
            qw0Var.w = false;
            qw0Var.N = false;
            qw0Var.K = false;
            qw0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? qw0Var.getUrl() : webResourceRequest.getUrl().toString();
            vw0 vw0Var = qw0Var.R;
            qw0Var.L = null;
            vw0Var.F();
            vw0 vw0Var2 = qw0Var.R;
            qw0Var.P = null;
            vw0Var2.getClass();
            vw0 vw0Var3 = qw0Var.R;
            qw0Var.h = true;
            webResourceError.getErrorCode();
            vw0Var3.B(true, webResourceError.getDescription() != null ? webResourceError.getDescription().toString() : null);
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
                bm.r(this.b);
                qw0Var.r = null;
                qw0Var.s = false;
                qw0Var.w = false;
                qw0Var.N = false;
                qw0Var.K = false;
                qw0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? qw0Var.getUrl() : webResourceRequest.getUrl().toString();
                vw0 vw0Var = qw0Var.R;
                qw0Var.L = null;
                vw0Var.F();
                vw0 vw0Var2 = qw0Var.R;
                qw0Var.P = null;
                vw0Var2.getClass();
                vw0 vw0Var3 = qw0Var.R;
                qw0Var.h = true;
                webResourceResponse.getStatusCode();
                vw0Var3.B(true, webResourceResponse.getReasonPhrase());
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
            if (!bm.O1(qw0Var.getContext())) {
                return true;
            }
            Context context = qw0Var.getContext();
            vw0 vw0Var = qw0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vw0Var == null ? null : vw0Var.e, context);
            de deVar = alertDialog$Builder.a;
            deVar.S = wi6.M0(2131752060, null);
            deVar.U = bm.R2(wi6.M0(2131752061, null), -1, 0, new dw0(this, (byte) 2), null);
            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
            deVar.setOnDismissListener(new o1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            zf4.g(e, true);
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
        if (webResourceRequest != null && vw0.n(webResourceRequest.getUrl())) {
            qw0Var.b("proxying ton");
            this.a = false;
            return vw0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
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
                                    bm.g3(new dw0(this, b));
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
                zf4.g(e, true);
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
                s11.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (s11.n(context, str, true)) {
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
                        zf4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    qw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    s11.r(qw0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (qw0Var.R == null || !s11.g(parse, false, null)) {
                if (parse != null) {
                    parse.toString();
                }
                qw0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
                return false;
            }
            if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                if (pk7.u1(qw0Var.R.N).M3 != null && pk7.u1(qw0Var.R.N).M3.contains(parse.getScheme())) {
                    vw0 vw0Var = qw0Var.R;
                    if (qw0Var.f != null) {
                        yv0 yv0Var4 = vw0Var.c;
                        if (yv0Var4 != null) {
                            yv0Var4.j();
                        } else {
                            Runnable runnable3 = qw0Var.V;
                            if (runnable3 != null) {
                                runnable3.run();
                                qw0Var.V = null;
                            }
                        }
                        vw0 vw0Var2 = qw0Var.f.R;
                        if (vw0Var2 != null && (yv0Var = vw0Var2.c) != null) {
                            yv0Var.b();
                        }
                    }
                    vw0Var.E(parse, null, !vw0Var.p0, false, false);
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
        boolean z = vw0.R0;
        if (str != null && vw0.n(Uri.parse(str))) {
            qw0Var.b("proxying ton");
            return vw0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
