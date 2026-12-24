// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sp4 implements cya {
    public final /* synthetic */ tp4 a;

    public sp4(tp4 tp4Var) {
        this.a = tp4Var;
    }

    @Override // cya
    public final void a(TLRPC.WebPage webPage, fi7 fi7Var) {
        xp4 xp4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = xp4.w0;
        n24.E0(xp4Var.P, fi7Var, xp4Var.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // cya
    public final boolean b() {
        return !this.a.w.s0.r();
    }

    @Override // cya
    public final void c(String str, boolean z) {
        xp4 xp4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = xp4.w0;
            xp4Var.g(str);
            return;
        }
        i01 j = j19.j(xp4Var.O, false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {xo6.M0(2131747379, null), xo6.M0(2131751690, null)};
        jj jjVar = new jj((Object) this, (Object) str, (byte) 5);
        j.O = charSequenceArr;
        j.N = jjVar;
        xp4Var.P.showDialog(j);
    }
}
