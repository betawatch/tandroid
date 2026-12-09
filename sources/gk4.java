// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gk4 implements fna {
    public final /* synthetic */ hk4 a;

    public gk4(hk4 hk4Var) {
        this.a = hk4Var;
    }

    @Override // fna
    public final void a(TLRPC.WebPage webPage, pa7 pa7Var) {
        kk4 kk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
        wx3.D0(kk4Var.M, pa7Var, kk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // fna
    public final boolean b() {
        return !this.a.w.p0.x();
    }

    @Override // fna
    public final void c(String str, boolean z) {
        kk4 kk4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
            kk4Var.g(str);
            return;
        }
        vy0 i = js8.i(kk4Var.L, false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {kh6.M0(2131747483, null), kh6.M0(2131751725, null)};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 5);
        i.L = charSequenceArr;
        i.K = iiVar;
        kk4Var.M.showDialog(i);
    }
}
