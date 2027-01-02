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
import org.telegram.ui.h;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class aw extends WebViewClient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if ("tg".equals(parse.getScheme())) {
                ((i8g) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    xc4.g(e, true);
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
                ew3 ew3Var = (ew3) obj;
                ImageView imageView = ew3Var.v1;
                if (!ew3Var.w1) {
                    ew3Var.q1.setVisibility(4);
                    ew3Var.p1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    break;
                }
                break;
            case 2:
                super.onPageFinished(webView, str);
                af8 af8Var = (af8) obj;
                c8 c8Var = af8Var.r;
                if (!af8Var.y) {
                    af8Var.n.setVisibility(4);
                    af8Var.h.setVisibility(4);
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
                i8g i8gVar = (i8g) obj;
                fw2 fw2Var = i8gVar.c;
                if (fw2Var != null && fw2Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    i8gVar.b.getContentView().setVisibility(0);
                    i8gVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(i8gVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(i8gVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(i8gVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(i8gVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(i8gVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(i8gVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new hsf(this, (byte) 16));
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
                    q7g q7gVar = (q7g) this.b;
                    if (webView == q7gVar.o) {
                        q7gVar.h();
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
                    q7g q7gVar = (q7g) this.b;
                    if (webView == q7gVar.o) {
                        q7gVar.h();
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
                q7g q7gVar = (q7g) this.b;
                if (webView == q7gVar.o) {
                    q7gVar.h();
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
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, ((h) obj).getContext());
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = md6.M0(2131752027, null);
                        bfVar.X = pm.S2(md6.M0(2131752028, null), -1, 0, new b1(this, (byte) 25), null);
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return false;
                }
            case 1:
                ew3 ew3Var = (ew3) obj;
                try {
                    if (pm.O1(ew3Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ew3Var.K0, ew3Var.getContext());
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = md6.M0(2131752027, null);
                        bfVar2.X = pm.S2(md6.M0(2131752028, null), -1, 0, new la3((Object) this, (byte) 28), null);
                        alertDialog$Builder2.j(md6.M0(2131747363, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                q7g q7gVar = (q7g) obj;
                if (webView == q7gVar.o) {
                    q7gVar.h();
                }
                return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((af8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.b(new uv7((Object) this, (Object) uri, (Object) webResourceRequest, (byte) 20));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                q7g q7gVar = (q7g) this.b;
                q7gVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && q7gVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(q7gVar.d))) {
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
                h hVar = (h) obj;
                if (!hVar.s) {
                    return false;
                }
                i4h.u(hVar.y.P, str);
                return true;
            case 1:
                if (!((ew3) obj).w1) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                i4h.u(webView.getContext(), str);
                return true;
            case 2:
                if (!((af8) obj).y) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                i4h.u(webView.getContext(), str);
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
                    q7g q7gVar = (q7g) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (q7gVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        q7gVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
