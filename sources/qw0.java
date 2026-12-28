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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class qw0 extends WebViewClient {
    public boolean a = true;
    public final pw0 b = new pw0(this, 0);
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ cx0 e;

    public qw0(cx0 cx0Var, boolean z, Context context) {
        this.e = cx0Var;
        this.c = z;
        this.d = context;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        f21 f21Var;
        boolean z2 = this.c;
        cx0 cx0Var = this.e;
        if (!z2 && ((f21Var = cx0Var.e) == null || !TextUtils.equals(f21Var.c, str))) {
            f21 f21Var2 = new f21();
            cx0Var.e = f21Var2;
            f21Var2.a = Utilities.c.nextLong();
            cx0Var.e.b = System.currentTimeMillis();
            cx0Var.e.c = hx0.r(cx0Var.getUrl());
            cx0Var.e.d = ovf.a(cx0Var);
            vsg.c(cx0Var.e);
        }
        cx0Var.b("doUpdateVisitedHistory " + str + " " + z);
        hx0 hx0Var = cx0Var.U;
        if (hx0Var != null) {
            hx0Var.G(!cx0Var.canGoBack(), !cx0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        hx0 hx0Var;
        cx0 cx0Var = this.e;
        cx0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !vwf.a("DOCUMENT_START_SCRIPT") && (hx0Var = cx0Var.U) != null) {
            boolean z2 = hx0.U0;
            if (hx0Var.o()) {
                cx0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (z) {
            cx0Var.R = true;
            String z22 = nm.z2(null, R.raw.webview_app_ext);
            boolean z3 = y21.a;
            cx0Var.c(z22.replace("$DEBUG$", "true"));
        } else {
            cx0Var.R = true;
            String z23 = nm.z2(null, R.raw.webview_ext);
            boolean z4 = y21.a;
            cx0Var.c(z23.replace("$DEBUG$", "true"));
            cx0Var.c(nm.z2(null, R.raw.webview_share));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        hx0 hx0Var;
        cx0 cx0Var = this.e;
        cx0Var.b = true;
        cx0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !vwf.a("DOCUMENT_START_SCRIPT") && (hx0Var = cx0Var.U) != null) {
            boolean z2 = hx0.U0;
            if (hx0Var.o()) {
                cx0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        hx0 hx0Var2 = cx0Var.U;
        if (hx0Var2 != null) {
            hx0Var2.S(str, true);
        } else {
            cx0Var.b("onPageFinished: no container");
        }
        if (z) {
            cx0Var.R = true;
            String z22 = nm.z2(null, R.raw.webview_app_ext);
            boolean z3 = y21.a;
            cx0Var.c(z22.replace("$DEBUG$", "true"));
        } else {
            cx0Var.R = true;
            String z23 = nm.z2(null, R.raw.webview_ext);
            boolean z4 = y21.a;
            cx0Var.c(z23.replace("$DEBUG$", "true"));
            cx0Var.c(nm.z2(null, R.raw.webview_share));
        }
        cx0Var.e();
        hx0 hx0Var3 = cx0Var.U;
        if (hx0Var3 != null) {
            if (!cx0Var.I) {
                cx0Var.getUrl();
            }
            hx0Var3.G(!cx0Var.canGoBack(), !cx0Var.canGoForward());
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
        hx0 hx0Var;
        boolean z = this.c;
        cx0 cx0Var = this.e;
        if (z && (hx0Var = cx0Var.U) != null) {
            hx0Var.w0++;
        }
        hx0 hx0Var2 = cx0Var.U;
        if (hx0Var2 != null) {
            boolean z2 = hx0.U0;
        }
        cx0Var.getSettings().setMediaPlaybackRequiresUserGesture(true);
        dz0 dz0Var = cx0Var.J;
        if (dz0Var != null) {
            dz0Var.dismiss();
            cx0Var.J = null;
        }
        cx0Var.e = null;
        cx0Var.r = null;
        cx0Var.s = false;
        cx0Var.w = false;
        cx0Var.Q = false;
        cx0Var.b("onPageStarted " + str);
        if (cx0Var.U != null && cx0Var.h && ((str2 = cx0Var.n) == null || !TextUtils.equals(str2, str))) {
            nm.i3(this.b, 40L);
        }
        hx0 hx0Var3 = cx0Var.U;
        if (hx0Var3 != null) {
            hx0Var3.G(!cx0Var.canGoBack(), !cx0Var.canGoForward());
        }
        super.onPageStarted(webView, str, bitmap);
        cx0Var.R = false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String str = "onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription());
        cx0 cx0Var = this.e;
        cx0Var.b(str);
        if (cx0Var.U != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            nm.r(this.b);
            cx0Var.r = null;
            cx0Var.s = false;
            cx0Var.w = false;
            cx0Var.Q = false;
            cx0Var.N = false;
            cx0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? cx0Var.getUrl() : webResourceRequest.getUrl().toString();
            hx0 hx0Var = cx0Var.U;
            cx0Var.O = null;
            hx0Var.F();
            hx0 hx0Var2 = cx0Var.U;
            cx0Var.S = null;
            hx0Var2.getClass();
            hx0 hx0Var3 = cx0Var.U;
            cx0Var.h = true;
            webResourceError.getErrorCode();
            hx0Var3.B(true, webResourceError.getDescription() != null ? webResourceError.getDescription().toString() : null);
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
        cx0 cx0Var = this.e;
        cx0Var.b(sb2);
        if (cx0Var.U != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                nm.r(this.b);
                cx0Var.r = null;
                cx0Var.s = false;
                cx0Var.w = false;
                cx0Var.Q = false;
                cx0Var.N = false;
                cx0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? cx0Var.getUrl() : webResourceRequest.getUrl().toString();
                hx0 hx0Var = cx0Var.U;
                cx0Var.O = null;
                hx0Var.F();
                hx0 hx0Var2 = cx0Var.U;
                cx0Var.S = null;
                hx0Var2.getClass();
                hx0 hx0Var3 = cx0Var.U;
                cx0Var.h = true;
                webResourceResponse.getStatusCode();
                hx0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        cx0 cx0Var = this.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            cx0Var.b(sb.toString());
        } else {
            cx0Var.b("onRenderProcessGone");
        }
        try {
            if (!nm.O1(cx0Var.getContext())) {
                return true;
            }
            Context context = cx0Var.getContext();
            hx0 hx0Var = cx0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hx0Var == null ? null : hx0Var.e, context);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = ki6.M0(2131752027, null);
            zeVar.X = nm.S2(ki6.M0(2131752028, null), -1, 0, new pw0(this, (byte) 2), null);
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            zeVar.setOnDismissListener(new n1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            tg4.g(e, true);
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
        cx0 cx0Var = this.e;
        cx0Var.b(sb2);
        if (webResourceRequest != null && hx0.n(webResourceRequest.getUrl())) {
            cx0Var.b("proxying ton");
            this.a = false;
            return hx0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && cx0Var.f != null && this.a) {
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
                        if (!cx0Var.I && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    cx0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    cx0Var.I = true;
                                    nm.h3(new pw0(this, b));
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
                tg4.g(e, true);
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
        kw0 kw0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            cx0 cx0Var = this.e;
            if (startsWith) {
                if (cx0Var.f != null) {
                    kw0 kw0Var2 = cx0Var.U.c;
                    if (kw0Var2 != null) {
                        kw0Var2.H();
                    } else {
                        Runnable runnable = cx0Var.b0;
                        if (runnable != null) {
                            runnable.run();
                            cx0Var.b0 = null;
                        }
                    }
                }
                e21.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (e21.n(context, str, true)) {
                    cx0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!cx0Var.b && !cx0Var.canGoBack()) {
                        kw0 kw0Var3 = cx0Var.U.c;
                        if (kw0Var3 != null) {
                            kw0Var3.H();
                            return true;
                        }
                        Runnable runnable2 = cx0Var.b0;
                        if (runnable2 != null) {
                            runnable2.run();
                            cx0Var.b0 = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            cx0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    cx0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    e21.r(cx0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (cx0Var.U == null || !e21.g(parse, false, null)) {
                if (parse != null) {
                    parse.toString();
                }
                cx0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
                return false;
            }
            if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                if (gj7.w1(cx0Var.U.Q).P3 != null && gj7.w1(cx0Var.U.Q).P3.contains(parse.getScheme())) {
                    hx0 hx0Var = cx0Var.U;
                    if (cx0Var.f != null) {
                        kw0 kw0Var4 = hx0Var.c;
                        if (kw0Var4 != null) {
                            kw0Var4.H();
                        } else {
                            Runnable runnable3 = cx0Var.b0;
                            if (runnable3 != null) {
                                runnable3.run();
                                cx0Var.b0 = null;
                            }
                        }
                        hx0 hx0Var2 = cx0Var.f.U;
                        if (hx0Var2 != null && (kw0Var = hx0Var2.c) != null) {
                            kw0Var.j();
                        }
                    }
                    hx0Var.E(parse, null, !hx0Var.s0, false, false);
                }
                cx0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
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
        cx0 cx0Var = this.e;
        cx0Var.b("shouldInterceptRequest " + str);
        boolean z = hx0.U0;
        if (str != null && hx0.n(Uri.parse(str))) {
            cx0Var.b("proxying ton");
            return hx0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
