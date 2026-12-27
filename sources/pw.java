// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import java.io.ByteArrayInputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.j;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class pw extends WebViewClient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if ("tg".equals(parse.getScheme())) {
                ((c5f) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        switch (this.a) {
            case 4:
                if (!a(str)) {
                    super.onLoadResource(webView, str);
                    break;
                }
                break;
            default:
                super.onLoadResource(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onPageFinished(webView, str);
                h24 h24Var = (h24) obj;
                ImageView imageView = h24Var.v1;
                if (!h24Var.w1) {
                    h24Var.q1.setVisibility(4);
                    h24Var.p1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    break;
                }
                break;
            case 2:
                super.onPageFinished(webView, str);
                hs8 hs8Var = (hs8) obj;
                c8 c8Var = hs8Var.r;
                if (!hs8Var.y) {
                    hs8Var.n.setVisibility(4);
                    hs8Var.h.setVisibility(4);
                    c8Var.setEnabled(true);
                    c8Var.setAlpha(1.0f);
                    break;
                }
                break;
            case 3:
            default:
                super.onPageFinished(webView, str);
                break;
            case 4:
                super.onPageFinished(webView, str);
                c5f c5fVar = (c5f) obj;
                l13 l13Var = c5fVar.c;
                if (l13Var != null && l13Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    c5fVar.b.getContentView().setVisibility(0);
                    c5fVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(c5fVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(c5fVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(c5fVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(c5fVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(c5fVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(c5fVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new ooe(this, (byte) 14));
                    animatorSet.setDuration(150L);
                    animatorSet.start();
                    break;
                }
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        switch (this.a) {
            case 3:
                if (webResourceRequest.isForMainFrame()) {
                    i4f i4fVar = (i4f) this.b;
                    if (webView == i4fVar.o) {
                        i4fVar.h();
                        break;
                    }
                }
                break;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        switch (this.a) {
            case 3:
                if (webResourceRequest.isForMainFrame()) {
                    i4f i4fVar = (i4f) this.b;
                    if (webView == i4fVar.o) {
                        i4fVar.h();
                        break;
                    }
                }
                break;
            default:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.a) {
            case 3:
                sslErrorHandler.cancel();
                i4f i4fVar = (i4f) this.b;
                if (webView == i4fVar.o) {
                    i4fVar.h();
                    break;
                }
                break;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, ((j) obj).getContext());
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = oo6.M0(2131752027, null);
                        dfVar.X = an.S2(oo6.M0(2131752028, null), -1, 0, new b1(this, (byte) 25), null);
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return false;
                }
            case 1:
                h24 h24Var = (h24) obj;
                try {
                    if (an.O1(h24Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, h24Var.K0, h24Var.getContext());
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = oo6.M0(2131752027, null);
                        dfVar2.X = an.S2(oo6.M0(2131752028, null), -1, 0, new ag3(this, (byte) 29), null);
                        alertDialog$Builder2.j(oo6.M0(2131747396, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                i4f i4fVar = (i4f) obj;
                if (webView == i4fVar.o) {
                    i4fVar.h();
                }
                return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((hs8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.b(new h98((Object) this, (Object) uri, (Object) webResourceRequest, (byte) 17));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                i4f i4fVar = (i4f) this.b;
                i4fVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && i4fVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(i4fVar.d))) {
                    return null;
                }
                return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
            default:
                return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j jVar = (j) obj;
                if (!jVar.s) {
                    return false;
                }
                f31.u(jVar.y.P, str);
                return true;
            case 1:
                if (!((h24) obj).w1) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                f31.u(webView.getContext(), str);
                return true;
            case 2:
                if (!((hs8) obj).y) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                f31.u(webView.getContext(), str);
                return true;
            case 3:
            default:
                return super.shouldOverrideUrlLoading(webView, str);
            case 4:
                return a(str) || super.shouldOverrideUrlLoading(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 3:
                if (webResourceRequest.isForMainFrame()) {
                    i4f i4fVar = (i4f) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (i4fVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        i4fVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
