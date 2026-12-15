// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uk4 implements koa {
    public final /* synthetic */ vk4 a;

    public uk4(vk4 vk4Var) {
        this.a = vk4Var;
    }

    @Override // koa
    public final void a(TLRPC.WebPage webPage, ab7 ab7Var) {
        yk4 yk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = yk4.t0;
        jy3.D0(yk4Var.M, ab7Var, yk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // koa
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override // koa
    public final void c(String str, boolean z) {
        yk4 yk4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = yk4.t0;
            yk4Var.g(str);
            return;
        }
        vy0 i = ct8.i(yk4Var.L, false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {hi6.M0(2131747459, null), hi6.M0(2131751726, null)};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 5);
        i.L = charSequenceArr;
        i.K = iiVar;
        yk4Var.M.showDialog(i);
    }
}
