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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cw0 extends WebViewClient {
    public boolean a = true;
    public final bw0 b = new bw0(this, 0);
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ow0 e;

    public cw0(ow0 ow0Var, boolean z, Context context) {
        this.e = ow0Var;
        this.c = z;
        this.d = context;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        p11 p11Var;
        boolean z2 = this.c;
        ow0 ow0Var = this.e;
        if (!z2 && ((p11Var = ow0Var.e) == null || !TextUtils.equals(p11Var.c, str))) {
            p11 p11Var2 = new p11();
            ow0Var.e = p11Var2;
            p11Var2.a = Utilities.c.nextLong();
            ow0Var.e.b = System.currentTimeMillis();
            ow0Var.e.c = sw0.r(ow0Var.getUrl());
            ow0Var.e.d = y6g.a(ow0Var);
            j4h.c(ow0Var.e);
        }
        ow0Var.b("doUpdateVisitedHistory " + str + " " + z);
        sw0 sw0Var = ow0Var.U;
        if (sw0Var != null) {
            sw0Var.G(!ow0Var.canGoBack(), !ow0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        sw0 sw0Var;
        ow0 ow0Var = this.e;
        ow0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !c8g.a("DOCUMENT_START_SCRIPT") && (sw0Var = ow0Var.U) != null) {
            boolean z2 = sw0.U0;
            if (sw0Var.o()) {
                ow0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (z) {
            ow0Var.R = true;
            String z22 = pm.z2(null, R.raw.webview_app_ext);
            boolean z3 = i21.a;
            ow0Var.c(z22.replace("$DEBUG$", "true"));
        } else {
            ow0Var.R = true;
            String z23 = pm.z2(null, R.raw.webview_ext);
            boolean z4 = i21.a;
            ow0Var.c(z23.replace("$DEBUG$", "true"));
            ow0Var.c(pm.z2(null, R.raw.webview_share));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        sw0 sw0Var;
        ow0 ow0Var = this.e;
        ow0Var.b = true;
        ow0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !c8g.a("DOCUMENT_START_SCRIPT") && (sw0Var = ow0Var.U) != null) {
            boolean z2 = sw0.U0;
            if (sw0Var.o()) {
                ow0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        sw0 sw0Var2 = ow0Var.U;
        if (sw0Var2 != null) {
            sw0Var2.S(str, true);
        } else {
            ow0Var.b("onPageFinished: no container");
        }
        if (z) {
            ow0Var.R = true;
            String z22 = pm.z2(null, R.raw.webview_app_ext);
            boolean z3 = i21.a;
            ow0Var.c(z22.replace("$DEBUG$", "true"));
        } else {
            ow0Var.R = true;
            String z23 = pm.z2(null, R.raw.webview_ext);
            boolean z4 = i21.a;
            ow0Var.c(z23.replace("$DEBUG$", "true"));
            ow0Var.c(pm.z2(null, R.raw.webview_share));
        }
        ow0Var.e();
        sw0 sw0Var3 = ow0Var.U;
        if (sw0Var3 != null) {
            if (!ow0Var.I) {
                ow0Var.getUrl();
            }
            sw0Var3.G(!ow0Var.canGoBack(), !ow0Var.canGoForward());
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
        sw0 sw0Var;
        boolean z = this.c;
        ow0 ow0Var = this.e;
        if (z && (sw0Var = ow0Var.U) != null) {
            sw0Var.w0++;
        }
        sw0 sw0Var2 = ow0Var.U;
        if (sw0Var2 != null) {
            boolean z2 = sw0.U0;
        }
        ow0Var.getSettings().setMediaPlaybackRequiresUserGesture(true);
        ny0 ny0Var = ow0Var.J;
        if (ny0Var != null) {
            ny0Var.dismiss();
            ow0Var.J = null;
        }
        ow0Var.e = null;
        ow0Var.r = null;
        ow0Var.s = false;
        ow0Var.w = false;
        ow0Var.Q = false;
        ow0Var.b("onPageStarted " + str);
        if (ow0Var.U != null && ow0Var.h && ((str2 = ow0Var.n) == null || !TextUtils.equals(str2, str))) {
            pm.i3(this.b, 40L);
        }
        sw0 sw0Var3 = ow0Var.U;
        if (sw0Var3 != null) {
            sw0Var3.G(!ow0Var.canGoBack(), !ow0Var.canGoForward());
        }
        super.onPageStarted(webView, str, bitmap);
        ow0Var.R = false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String str = "onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription());
        ow0 ow0Var = this.e;
        ow0Var.b(str);
        if (ow0Var.U != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            pm.r(this.b);
            ow0Var.r = null;
            ow0Var.s = false;
            ow0Var.w = false;
            ow0Var.Q = false;
            ow0Var.N = false;
            ow0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? ow0Var.getUrl() : webResourceRequest.getUrl().toString();
            sw0 sw0Var = ow0Var.U;
            ow0Var.O = null;
            sw0Var.F();
            sw0 sw0Var2 = ow0Var.U;
            ow0Var.S = null;
            sw0Var2.getClass();
            sw0 sw0Var3 = ow0Var.U;
            ow0Var.h = true;
            webResourceError.getErrorCode();
            sw0Var3.B(true, webResourceError.getDescription() != null ? webResourceError.getDescription().toString() : null);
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
        ow0 ow0Var = this.e;
        ow0Var.b(sb2);
        if (ow0Var.U != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                pm.r(this.b);
                ow0Var.r = null;
                ow0Var.s = false;
                ow0Var.w = false;
                ow0Var.Q = false;
                ow0Var.N = false;
                ow0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? ow0Var.getUrl() : webResourceRequest.getUrl().toString();
                sw0 sw0Var = ow0Var.U;
                ow0Var.O = null;
                sw0Var.F();
                sw0 sw0Var2 = ow0Var.U;
                ow0Var.S = null;
                sw0Var2.getClass();
                sw0 sw0Var3 = ow0Var.U;
                ow0Var.h = true;
                webResourceResponse.getStatusCode();
                sw0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        ow0 ow0Var = this.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            ow0Var.b(sb.toString());
        } else {
            ow0Var.b("onRenderProcessGone");
        }
        try {
            if (!pm.O1(ow0Var.getContext())) {
                return true;
            }
            Context context = ow0Var.getContext();
            sw0 sw0Var = ow0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sw0Var == null ? null : sw0Var.e, context);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = md6.M0(2131752027, null);
            bfVar.X = pm.S2(md6.M0(2131752028, null), -1, 0, new bw0(this, (byte) 2), null);
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
            bfVar.setOnDismissListener(new n1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            xc4.g(e, true);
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
        ow0 ow0Var = this.e;
        ow0Var.b(sb2);
        if (webResourceRequest != null && sw0.n(webResourceRequest.getUrl())) {
            ow0Var.b("proxying ton");
            this.a = false;
            return sw0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && ow0Var.f != null && this.a) {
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
                        if (!ow0Var.I && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    ow0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    ow0Var.I = true;
                                    pm.h3(new bw0(this, b));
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
                xc4.g(e, true);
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
        wv0 wv0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            ow0 ow0Var = this.e;
            if (startsWith) {
                if (ow0Var.f != null) {
                    wv0 wv0Var2 = ow0Var.U.c;
                    if (wv0Var2 != null) {
                        wv0Var2.S();
                    } else {
                        Runnable runnable = ow0Var.b0;
                        if (runnable != null) {
                            runnable.run();
                            ow0Var.b0 = null;
                        }
                    }
                }
                i4h.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (i4h.n(context, str, true)) {
                    ow0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!ow0Var.b && !ow0Var.canGoBack()) {
                        wv0 wv0Var3 = ow0Var.U.c;
                        if (wv0Var3 != null) {
                            wv0Var3.S();
                            return true;
                        }
                        Runnable runnable2 = ow0Var.b0;
                        if (runnable2 != null) {
                            runnable2.run();
                            ow0Var.b0 = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            ow0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    ow0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    i4h.r(ow0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (ow0Var.U == null || !i4h.g(parse, false, null)) {
                if (parse != null) {
                    parse.toString();
                }
                ow0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
                return false;
            }
            if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                if (rd7.w1(ow0Var.U.Q).P3 != null && rd7.w1(ow0Var.U.Q).P3.contains(parse.getScheme())) {
                    sw0 sw0Var = ow0Var.U;
                    if (ow0Var.f != null) {
                        wv0 wv0Var4 = sw0Var.c;
                        if (wv0Var4 != null) {
                            wv0Var4.S();
                        } else {
                            Runnable runnable3 = ow0Var.b0;
                            if (runnable3 != null) {
                                runnable3.run();
                                ow0Var.b0 = null;
                            }
                        }
                        sw0 sw0Var2 = ow0Var.f.U;
                        if (sw0Var2 != null && (wv0Var = sw0Var2.c) != null) {
                            wv0Var.h();
                        }
                    }
                    sw0Var.E(parse, null, !sw0Var.s0, false, false);
                }
                ow0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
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
        ow0 ow0Var = this.e;
        ow0Var.b("shouldInterceptRequest " + str);
        boolean z = sw0.U0;
        if (str != null && sw0.n(Uri.parse(str))) {
            ow0Var.b("proxying ton");
            return sw0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
