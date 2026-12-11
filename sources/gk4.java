// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gk4 implements yma {
    public final /* synthetic */ hk4 a;

    public gk4(hk4 hk4Var) {
        this.a = hk4Var;
    }

    @Override // yma
    public final void a(TLRPC.WebPage webPage, ca7 ca7Var) {
        kk4 kk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
        tx3.D0(kk4Var.M, ca7Var, kk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // yma
    public final boolean b() {
        return !this.a.w.p0.U();
    }

    @Override // yma
    public final void c(String str, boolean z) {
        kk4 kk4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
            kk4Var.g(str);
            return;
        }
        vy0 i = zr8.i(kk4Var.L, false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {jh6.M0(2131747475, null), jh6.M0(2131751726, null)};
        hi hiVar = new hi((Object) this, (Object) str, (byte) 5);
        i.L = charSequenceArr;
        i.K = hiVar;
        kk4Var.M.showDialog(i);
    }
}
