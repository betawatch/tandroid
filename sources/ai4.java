// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ai4 implements vha {
    public final /* synthetic */ bi4 a;

    public ai4(bi4 bi4Var) {
        this.a = bi4Var;
    }

    @Override // vha
    public final void a(TLRPC.WebPage webPage, s67 s67Var) {
        fi4 fi4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = fi4.t0;
        nw3.J0(fi4Var.M, s67Var, fi4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // vha
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override // vha
    public final void c(String str, boolean z) {
        fi4 fi4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = fi4.t0;
            fi4Var.g(str);
            return;
        }
        my0 i = um8.i(fi4Var.L, false, 1, null);
        i.P = str;
        i.Q = false;
        CharSequence[] charSequenceArr = {nd6.M0(2131747512, null), nd6.M0(2131751700, null)};
        oi oiVar = new oi((Object) this, (Object) str, (byte) 5);
        i.M = charSequenceArr;
        i.L = oiVar;
        fi4Var.M.showDialog(i);
    }
}
