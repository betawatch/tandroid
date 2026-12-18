// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lo4 implements lwa {
    public final /* synthetic */ mo4 a;

    public lo4(mo4 mo4Var) {
        this.a = mo4Var;
    }

    @Override // lwa
    public final void a(TLRPC.WebPage webPage, ug7 ug7Var) {
        po4 po4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = po4.w0;
        f14.D0(po4Var.P, ug7Var, po4Var.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // lwa
    public final boolean b() {
        return !this.a.w.s0.k();
    }

    @Override // lwa
    public final void c(String str, boolean z) {
        po4 po4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = po4.w0;
            po4Var.g(str);
            return;
        }
        jz0 i = wz8.i(po4Var.O, false, 1, null);
        i.R = str;
        i.S = false;
        CharSequence[] charSequenceArr = {on6.M0(2131747423, null), on6.M0(2131751726, null)};
        ji jiVar = new ji((Object) this, (Object) str, (byte) 5);
        i.O = charSequenceArr;
        i.N = jiVar;
        po4Var.P.showDialog(i);
    }
}
