// default package

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kj8 extends WebViewClient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ p c;

    public /* synthetic */ kj8(p pVar, Context context, byte b) {
        this.a = b;
        this.c = pVar;
        this.b = context;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        byte b = this.a;
        p pVar = this.c;
        switch (b) {
            case 0:
                super.onPageFinished(webView, str);
                pVar.D0 = false;
                pVar.V0(true, false);
                pVar.Y0();
                break;
            default:
                super.onPageFinished(webView, str);
                pVar.D0 = false;
                pVar.V0(true, false);
                pVar.Y0();
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        byte b = this.a;
        p pVar = this.c;
        switch (b) {
            case 0:
                try {
                    if (cn.O1(pVar.getParentActivity())) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pVar.c1, pVar.getParentActivity());
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = xo6.M0(2131752027, null);
                        efVar.X = cn.R2(xo6.M0(2131752028, null), -1, 0, new x28(this, (byte) 18), null);
                        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                        alertDialog$Builder.o();
                        break;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    return false;
                }
                break;
            default:
                try {
                    if (cn.O1(pVar.getParentActivity())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, pVar.c1, pVar.getParentActivity());
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = xo6.M0(2131752027, null);
                        efVar2.X = cn.R2(xo6.M0(2131752028, null), -1, 0, new x28(this, (byte) 20), null);
                        alertDialog$Builder2.j(xo6.M0(2131747393, null), null);
                        alertDialog$Builder2.o();
                        break;
                    }
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return false;
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        r8 = super.shouldOverrideUrlLoading(r13, r14);
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Uri parse;
        byte b = this.a;
        Context context = this.b;
        boolean z = true;
        p pVar = this.c;
        switch (b) {
            case 0:
                try {
                    Uri parse2 = Uri.parse(str);
                    if ("t.me".equals(parse2.getHost())) {
                        pVar.p0();
                    } else if (!p.l1.contains(parse2.getScheme())) {
                        if (p.k1.contains(parse2.getScheme())) {
                            return false;
                        }
                        try {
                            if (pVar.getParentActivity() != null) {
                                pVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", parse2), j38.n3);
                            }
                        } catch (ActivityNotFoundException unused) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = pVar.t0;
                            efVar.X = xo6.M0(2131746991, null);
                            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                            alertDialog$Builder.o();
                        }
                    }
                    return true;
                } catch (Exception unused2) {
                    return false;
                }
            default:
                pVar.H = !str.equals(pVar.y);
                try {
                    parse = Uri.parse(str);
                } catch (Exception unused3) {
                    z = super.shouldOverrideUrlLoading(webView, str);
                }
                if ("t.me".equals(parse.getHost())) {
                    pVar.p0();
                } else if (!p.l1.contains(parse.getScheme())) {
                    if (!p.k1.contains(parse.getScheme())) {
                        try {
                            if (pVar.getParentActivity() != null) {
                                pVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", parse), j38.n3);
                            }
                        } catch (ActivityNotFoundException unused4) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                            ef efVar2 = alertDialog$Builder2.a;
                            efVar2.V = pVar.t0;
                            efVar2.X = xo6.M0(2131746991, null);
                            alertDialog$Builder2.j(xo6.M0(2131747393, null), null);
                            alertDialog$Builder2.o();
                        }
                    }
                    z = super.shouldOverrideUrlLoading(webView, str);
                }
                return z;
        }
    }
}
