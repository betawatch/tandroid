// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sk4 implements hoa {
    public final /* synthetic */ tk4 a;

    public sk4(tk4 tk4Var) {
        this.a = tk4Var;
    }

    @Override // hoa
    public final void a(TLRPC.WebPage webPage, xa7 xa7Var) {
        wk4 wk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = wk4.t0;
        hy3.D0(wk4Var.M, xa7Var, wk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // hoa
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override // hoa
    public final void c(String str, boolean z) {
        wk4 wk4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = wk4.t0;
            wk4Var.g(str);
            return;
        }
        vy0 i = zs8.i(wk4Var.L, false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {fi6.M0(2131747459, null), fi6.M0(2131751726, null)};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 5);
        i.L = charSequenceArr;
        i.K = iiVar;
        wk4Var.M.showDialog(i);
    }
}
