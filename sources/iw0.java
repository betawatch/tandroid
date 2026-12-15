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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class iw0 extends WebViewClient {
    public boolean a = true;
    public final hw0 b = new hw0(this, 0);
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ uw0 e;

    public iw0(uw0 uw0Var, boolean z, Context context) {
        this.e = uw0Var;
        this.c = z;
        this.d = context;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        w11 w11Var;
        boolean z2 = this.c;
        uw0 uw0Var = this.e;
        if (!z2 && ((w11Var = uw0Var.e) == null || !TextUtils.equals(w11Var.c, str))) {
            w11 w11Var2 = new w11();
            uw0Var.e = w11Var2;
            w11Var2.a = Utilities.c.nextLong();
            uw0Var.e.b = System.currentTimeMillis();
            uw0Var.e.c = zw0.r(uw0Var.getUrl());
            uw0Var.e.d = q8d.a(uw0Var);
            w4e.c(uw0Var.e);
        }
        uw0Var.b("doUpdateVisitedHistory " + str + " " + z);
        zw0 zw0Var = uw0Var.R;
        if (zw0Var != null) {
            zw0Var.G(!uw0Var.canGoBack(), !uw0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        zw0 zw0Var;
        uw0 uw0Var = this.e;
        uw0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !v9d.a("DOCUMENT_START_SCRIPT") && (zw0Var = uw0Var.R) != null) {
            boolean z2 = zw0.R0;
            if (zw0Var.o()) {
                uw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (z) {
            uw0Var.O = true;
            String y2 = bm.y2(null, R.raw.webview_app_ext);
            boolean z3 = o21.a;
            uw0Var.c(y2.replace("$DEBUG$", "true"));
        } else {
            uw0Var.O = true;
            String y22 = bm.y2(null, R.raw.webview_ext);
            boolean z4 = o21.a;
            uw0Var.c(y22.replace("$DEBUG$", "true"));
            uw0Var.c(bm.y2(null, R.raw.webview_share));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        zw0 zw0Var;
        uw0 uw0Var = this.e;
        uw0Var.b = true;
        uw0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !v9d.a("DOCUMENT_START_SCRIPT") && (zw0Var = uw0Var.R) != null) {
            boolean z2 = zw0.R0;
            if (zw0Var.o()) {
                uw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        zw0 zw0Var2 = uw0Var.R;
        if (zw0Var2 != null) {
            zw0Var2.S(str, true);
        } else {
            uw0Var.b("onPageFinished: no container");
        }
        if (z) {
            uw0Var.O = true;
            String y2 = bm.y2(null, R.raw.webview_app_ext);
            boolean z3 = o21.a;
            uw0Var.c(y2.replace("$DEBUG$", "true"));
        } else {
            uw0Var.O = true;
            String y22 = bm.y2(null, R.raw.webview_ext);
            boolean z4 = o21.a;
            uw0Var.c(y22.replace("$DEBUG$", "true"));
            uw0Var.c(bm.y2(null, R.raw.webview_share));
        }
        uw0Var.e();
        zw0 zw0Var3 = uw0Var.R;
        if (zw0Var3 != null) {
            if (!uw0Var.F) {
                uw0Var.getUrl();
            }
            zw0Var3.G(!uw0Var.canGoBack(), !uw0Var.canGoForward());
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
        zw0 zw0Var;
        boolean z = this.c;
        uw0 uw0Var = this.e;
        if (z && (zw0Var = uw0Var.R) != null) {
            zw0Var.t0++;
        }
        zw0 zw0Var2 = uw0Var.R;
        if (zw0Var2 != null) {
            boolean z2 = zw0.R0;
        }
        uw0Var.getSettings().setMediaPlaybackRequiresUserGesture(true);
        vy0 vy0Var = uw0Var.G;
        if (vy0Var != null) {
            vy0Var.dismiss();
            uw0Var.G = null;
        }
        uw0Var.e = null;
        uw0Var.r = null;
        uw0Var.s = false;
        uw0Var.w = false;
        uw0Var.N = false;
        uw0Var.b("onPageStarted " + str);
        if (uw0Var.R != null && uw0Var.h && ((str2 = uw0Var.n) == null || !TextUtils.equals(str2, str))) {
            bm.g3(this.b, 40L);
        }
        zw0 zw0Var3 = uw0Var.R;
        if (zw0Var3 != null) {
            zw0Var3.G(!uw0Var.canGoBack(), !uw0Var.canGoForward());
        }
        super.onPageStarted(webView, str, bitmap);
        uw0Var.O = false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String str = "onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription());
        uw0 uw0Var = this.e;
        uw0Var.b(str);
        if (uw0Var.R != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            bm.r(this.b);
            uw0Var.r = null;
            uw0Var.s = false;
            uw0Var.w = false;
            uw0Var.N = false;
            uw0Var.K = false;
            uw0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? uw0Var.getUrl() : webResourceRequest.getUrl().toString();
            zw0 zw0Var = uw0Var.R;
            uw0Var.L = null;
            zw0Var.F();
            zw0 zw0Var2 = uw0Var.R;
            uw0Var.P = null;
            zw0Var2.getClass();
            zw0 zw0Var3 = uw0Var.R;
            uw0Var.h = true;
            webResourceError.getErrorCode();
            zw0Var3.B(true, webResourceError.getDescription() != null ? webResourceError.getDescription().toString() : null);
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
        uw0 uw0Var = this.e;
        uw0Var.b(sb2);
        if (uw0Var.R != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                bm.r(this.b);
                uw0Var.r = null;
                uw0Var.s = false;
                uw0Var.w = false;
                uw0Var.N = false;
                uw0Var.K = false;
                uw0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? uw0Var.getUrl() : webResourceRequest.getUrl().toString();
                zw0 zw0Var = uw0Var.R;
                uw0Var.L = null;
                zw0Var.F();
                zw0 zw0Var2 = uw0Var.R;
                uw0Var.P = null;
                zw0Var2.getClass();
                zw0 zw0Var3 = uw0Var.R;
                uw0Var.h = true;
                webResourceResponse.getStatusCode();
                zw0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        uw0 uw0Var = this.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            uw0Var.b(sb.toString());
        } else {
            uw0Var.b("onRenderProcessGone");
        }
        try {
            if (!bm.N1(uw0Var.getContext())) {
                return true;
            }
            Context context = uw0Var.getContext();
            zw0 zw0Var = uw0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw0Var == null ? null : zw0Var.e, context);
            de deVar = alertDialog$Builder.a;
            deVar.S = fi6.M0(2131752063, null);
            deVar.U = bm.Q2(fi6.M0(2131752064, null), -1, 0, new hw0(this, (byte) 2), null);
            alertDialog$Builder.j(fi6.M0(2131747473, null), null);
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
        uw0 uw0Var = this.e;
        uw0Var.b(sb2);
        if (webResourceRequest != null && zw0.n(webResourceRequest.getUrl())) {
            uw0Var.b("proxying ton");
            this.a = false;
            return zw0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && uw0Var.f != null && this.a) {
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
                        if (!uw0Var.F && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    uw0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    uw0Var.F = true;
                                    bm.f3(new hw0(this, b));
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
        cw0 cw0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            uw0 uw0Var = this.e;
            if (startsWith) {
                if (uw0Var.f != null) {
                    cw0 cw0Var2 = uw0Var.R.c;
                    if (cw0Var2 != null) {
                        cw0Var2.j();
                    } else {
                        Runnable runnable = uw0Var.V;
                        if (runnable != null) {
                            runnable.run();
                            uw0Var.V = null;
                        }
                    }
                }
                v11.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (v11.n(context, str, true)) {
                    uw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!uw0Var.b && !uw0Var.canGoBack()) {
                        cw0 cw0Var3 = uw0Var.R.c;
                        if (cw0Var3 != null) {
                            cw0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = uw0Var.V;
                        if (runnable2 != null) {
                            runnable2.run();
                            uw0Var.V = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            uw0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    uw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    v11.r(uw0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (uw0Var.R == null || !v11.g(parse, false, null)) {
                if (parse != null) {
                    parse.toString();
                }
                uw0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
                return false;
            }
            if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                if (ij7.s1(uw0Var.R.N).M3 != null && ij7.s1(uw0Var.R.N).M3.contains(parse.getScheme())) {
                    zw0 zw0Var = uw0Var.R;
                    if (uw0Var.f != null) {
                        cw0 cw0Var4 = zw0Var.c;
                        if (cw0Var4 != null) {
                            cw0Var4.j();
                        } else {
                            Runnable runnable3 = uw0Var.V;
                            if (runnable3 != null) {
                                runnable3.run();
                                uw0Var.V = null;
                            }
                        }
                        zw0 zw0Var2 = uw0Var.f.R;
                        if (zw0Var2 != null && (cw0Var = zw0Var2.c) != null) {
                            cw0Var.b();
                        }
                    }
                    zw0Var.E(parse, null, !zw0Var.p0, false, false);
                }
                uw0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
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
        uw0 uw0Var = this.e;
        uw0Var.b("shouldInterceptRequest " + str);
        boolean z = zw0.R0;
        if (str != null && zw0.n(Uri.parse(str))) {
            uw0Var.b("proxying ton");
            return zw0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
