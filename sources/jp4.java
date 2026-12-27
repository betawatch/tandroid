// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jp4 implements twa {
    public final /* synthetic */ kp4 a;

    public jp4(kp4 kp4Var) {
        this.a = kp4Var;
    }

    @Override // twa
    public final void a(TLRPC.WebPage webPage, hh7 hh7Var) {
        np4 np4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = np4.w0;
        h24.E0(np4Var.P, hh7Var, np4Var.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // twa
    public final boolean b() {
        return !this.a.w.s0.z();
    }

    @Override // twa
    public final void c(String str, boolean z) {
        np4 np4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = np4.w0;
            np4Var.g(str);
            return;
        }
        d01 j = g09.j(np4Var.O, false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {oo6.M0(2131747382, null), oo6.M0(2131751690, null)};
        ij ijVar = new ij((Object) this, (Object) str, (byte) 5);
        j.O = charSequenceArr;
        j.N = ijVar;
        np4Var.P.showDialog(j);
    }
}
