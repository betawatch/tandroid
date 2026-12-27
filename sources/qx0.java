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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qx0 extends WebViewClient {
    public boolean a = true;
    public final px0 b = new px0(this, 0);
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ cy0 e;

    public qx0(cy0 cy0Var, boolean z, Context context) {
        this.e = cy0Var;
        this.c = z;
        this.d = context;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        g31 g31Var;
        boolean z2 = this.c;
        cy0 cy0Var = this.e;
        if (!z2 && ((g31Var = cy0Var.e) == null || !TextUtils.equals(g31Var.c, str))) {
            g31 g31Var2 = new g31();
            cy0Var.e = g31Var2;
            g31Var2.a = Utilities.c.nextLong();
            cy0Var.e.b = System.currentTimeMillis();
            cy0Var.e.c = hy0.r(cy0Var.getUrl());
            cy0Var.e.d = p3f.a(cy0Var);
            p0g.c(cy0Var.e);
        }
        cy0Var.b("doUpdateVisitedHistory " + str + " " + z);
        hy0 hy0Var = cy0Var.U;
        if (hy0Var != null) {
            hy0Var.G(!cy0Var.canGoBack(), !cy0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        hy0 hy0Var;
        cy0 cy0Var = this.e;
        cy0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !v4f.a("DOCUMENT_START_SCRIPT") && (hy0Var = cy0Var.U) != null) {
            boolean z2 = hy0.U0;
            if (hy0Var.o()) {
                cy0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (z) {
            cy0Var.R = true;
            String z22 = an.z2(null, R.raw.webview_app_ext);
            boolean z3 = z31.a;
            cy0Var.c(z22.replace("$DEBUG$", "true"));
        } else {
            cy0Var.R = true;
            String z23 = an.z2(null, R.raw.webview_ext);
            boolean z4 = z31.a;
            cy0Var.c(z23.replace("$DEBUG$", "true"));
            cy0Var.c(an.z2(null, R.raw.webview_share));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        hy0 hy0Var;
        cy0 cy0Var = this.e;
        cy0Var.b = true;
        cy0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !v4f.a("DOCUMENT_START_SCRIPT") && (hy0Var = cy0Var.U) != null) {
            boolean z2 = hy0.U0;
            if (hy0Var.o()) {
                cy0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        hy0 hy0Var2 = cy0Var.U;
        if (hy0Var2 != null) {
            hy0Var2.S(str, true);
        } else {
            cy0Var.b("onPageFinished: no container");
        }
        if (z) {
            cy0Var.R = true;
            String z22 = an.z2(null, R.raw.webview_app_ext);
            boolean z3 = z31.a;
            cy0Var.c(z22.replace("$DEBUG$", "true"));
        } else {
            cy0Var.R = true;
            String z23 = an.z2(null, R.raw.webview_ext);
            boolean z4 = z31.a;
            cy0Var.c(z23.replace("$DEBUG$", "true"));
            cy0Var.c(an.z2(null, R.raw.webview_share));
        }
        cy0Var.e();
        hy0 hy0Var3 = cy0Var.U;
        if (hy0Var3 != null) {
            if (!cy0Var.I) {
                cy0Var.getUrl();
            }
            hy0Var3.G(!cy0Var.canGoBack(), !cy0Var.canGoForward());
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
        hy0 hy0Var;
        boolean z = this.c;
        cy0 cy0Var = this.e;
        if (z && (hy0Var = cy0Var.U) != null) {
            hy0Var.w0++;
        }
        hy0 hy0Var2 = cy0Var.U;
        if (hy0Var2 != null) {
            boolean z2 = hy0.U0;
        }
        cy0Var.getSettings().setMediaPlaybackRequiresUserGesture(true);
        d01 d01Var = cy0Var.J;
        if (d01Var != null) {
            d01Var.dismiss();
            cy0Var.J = null;
        }
        cy0Var.e = null;
        cy0Var.r = null;
        cy0Var.s = false;
        cy0Var.w = false;
        cy0Var.Q = false;
        cy0Var.b("onPageStarted " + str);
        if (cy0Var.U != null && cy0Var.h && ((str2 = cy0Var.n) == null || !TextUtils.equals(str2, str))) {
            an.i3(this.b, 40L);
        }
        hy0 hy0Var3 = cy0Var.U;
        if (hy0Var3 != null) {
            hy0Var3.G(!cy0Var.canGoBack(), !cy0Var.canGoForward());
        }
        super.onPageStarted(webView, str, bitmap);
        cy0Var.R = false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String str = "onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription());
        cy0 cy0Var = this.e;
        cy0Var.b(str);
        if (cy0Var.U != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            an.r(this.b);
            cy0Var.r = null;
            cy0Var.s = false;
            cy0Var.w = false;
            cy0Var.Q = false;
            cy0Var.N = false;
            cy0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? cy0Var.getUrl() : webResourceRequest.getUrl().toString();
            hy0 hy0Var = cy0Var.U;
            cy0Var.O = null;
            hy0Var.F();
            hy0 hy0Var2 = cy0Var.U;
            cy0Var.S = null;
            hy0Var2.getClass();
            hy0 hy0Var3 = cy0Var.U;
            cy0Var.h = true;
            webResourceError.getErrorCode();
            hy0Var3.B(true, webResourceError.getDescription() != null ? webResourceError.getDescription().toString() : null);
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
        cy0 cy0Var = this.e;
        cy0Var.b(sb2);
        if (cy0Var.U != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                an.r(this.b);
                cy0Var.r = null;
                cy0Var.s = false;
                cy0Var.w = false;
                cy0Var.Q = false;
                cy0Var.N = false;
                cy0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? cy0Var.getUrl() : webResourceRequest.getUrl().toString();
                hy0 hy0Var = cy0Var.U;
                cy0Var.O = null;
                hy0Var.F();
                hy0 hy0Var2 = cy0Var.U;
                cy0Var.S = null;
                hy0Var2.getClass();
                hy0 hy0Var3 = cy0Var.U;
                cy0Var.h = true;
                webResourceResponse.getStatusCode();
                hy0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        cy0 cy0Var = this.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            cy0Var.b(sb.toString());
        } else {
            cy0Var.b("onRenderProcessGone");
        }
        try {
            if (!an.O1(cy0Var.getContext())) {
                return true;
            }
            Context context = cy0Var.getContext();
            hy0 hy0Var = cy0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hy0Var == null ? null : hy0Var.e, context);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = oo6.M0(2131752027, null);
            dfVar.X = an.S2(oo6.M0(2131752028, null), -1, 0, new px0(this, (byte) 2), null);
            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
            dfVar.setOnDismissListener(new n1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            lk4.g(e, true);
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
        cy0 cy0Var = this.e;
        cy0Var.b(sb2);
        if (webResourceRequest != null && hy0.n(webResourceRequest.getUrl())) {
            cy0Var.b("proxying ton");
            this.a = false;
            return hy0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && cy0Var.f != null && this.a) {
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
                        if (!cy0Var.I && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    cy0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    cy0Var.I = true;
                                    an.h3(new px0(this, b));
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
                lk4.g(e, true);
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
        kx0 kx0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            cy0 cy0Var = this.e;
            if (startsWith) {
                if (cy0Var.f != null) {
                    kx0 kx0Var2 = cy0Var.U.c;
                    if (kx0Var2 != null) {
                        kx0Var2.j();
                    } else {
                        Runnable runnable = cy0Var.b0;
                        if (runnable != null) {
                            runnable.run();
                            cy0Var.b0 = null;
                        }
                    }
                }
                f31.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (f31.n(context, str, true)) {
                    cy0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!cy0Var.b && !cy0Var.canGoBack()) {
                        kx0 kx0Var3 = cy0Var.U.c;
                        if (kx0Var3 != null) {
                            kx0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = cy0Var.b0;
                        if (runnable2 != null) {
                            runnable2.run();
                            cy0Var.b0 = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            cy0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    cy0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    f31.r(cy0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (cy0Var.U == null || !f31.g(parse, false, null)) {
                if (parse != null) {
                    parse.toString();
                }
                cy0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
                return false;
            }
            if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                if (wp7.w1(cy0Var.U.Q).P3 != null && wp7.w1(cy0Var.U.Q).P3.contains(parse.getScheme())) {
                    hy0 hy0Var = cy0Var.U;
                    if (cy0Var.f != null) {
                        kx0 kx0Var4 = hy0Var.c;
                        if (kx0Var4 != null) {
                            kx0Var4.j();
                        } else {
                            Runnable runnable3 = cy0Var.b0;
                            if (runnable3 != null) {
                                runnable3.run();
                                cy0Var.b0 = null;
                            }
                        }
                        hy0 hy0Var2 = cy0Var.f.U;
                        if (hy0Var2 != null && (kx0Var = hy0Var2.c) != null) {
                            kx0Var.b();
                        }
                    }
                    hy0Var.E(parse, null, !hy0Var.s0, false, false);
                }
                cy0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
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
        cy0 cy0Var = this.e;
        cy0Var.b("shouldInterceptRequest " + str);
        boolean z = hy0.U0;
        if (str != null && hy0.n(Uri.parse(str))) {
            cy0Var.b("proxying ton");
            return hy0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
