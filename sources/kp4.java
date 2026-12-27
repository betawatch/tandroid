// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kp4 implements txa {
    public final /* synthetic */ lp4 a;

    public kp4(lp4 lp4Var) {
        this.a = lp4Var;
    }

    @Override // txa
    public final void a(TLRPC.WebPage webPage, vh7 vh7Var) {
        op4 op4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = op4.w0;
        i24.E0(op4Var.P, vh7Var, op4Var.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // txa
    public final boolean b() {
        return !this.a.w.s0.z();
    }

    @Override // txa
    public final void c(String str, boolean z) {
        op4 op4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = op4.w0;
            op4Var.g(str);
            return;
        }
        d01 j = g19.j(op4Var.O, false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {qo6.M0(2131747382, null), qo6.M0(2131751690, null)};
        ij ijVar = new ij((Object) this, (Object) str, (byte) 5);
        j.O = charSequenceArr;
        j.N = ijVar;
        op4Var.P.showDialog(j);
    }
}
