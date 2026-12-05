// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ak4 implements xla {
    public final /* synthetic */ bk4 a;

    public ak4(bk4 bk4Var) {
        this.a = bk4Var;
    }

    @Override // xla
    public final void a(TLRPC.WebPage webPage, e97 e97Var) {
        ek4 ek4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = ek4.t0;
        nx3.D0(ek4Var.M, e97Var, ek4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // xla
    public final boolean b() {
        return !this.a.w.p0.A0();
    }

    @Override // xla
    public final void c(String str, boolean z) {
        ek4 ek4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = ek4.t0;
            ek4Var.g(str);
            return;
        }
        ly0 i = xq8.i(ek4Var.L, false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {ag6.M0(2131747491, null), ag6.M0(2131751724, null)};
        wh whVar = new wh((Object) this, (Object) str, (byte) 5);
        i.L = charSequenceArr;
        i.K = whVar;
        ek4Var.M.showDialog(i);
    }
}
