// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rk4 implements lqa {
    public final /* synthetic */ sk4 a;

    public rk4(sk4 sk4Var) {
        this.a = sk4Var;
    }

    @Override // lqa
    public final void a(TLRPC.WebPage webPage, fc7 fc7Var) {
        vk4 vk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = vk4.t0;
        ly3.E0(vk4Var.M, fc7Var, vk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // lqa
    public final boolean b() {
        return !this.a.w.p0.m();
    }

    @Override // lqa
    public final void c(String str, boolean z) {
        vk4 vk4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = vk4.t0;
            vk4Var.g(str);
            return;
        }
        ry0 j = vu8.j(vk4Var.L, false, 1, null);
        j.O = str;
        j.P = false;
        CharSequence[] charSequenceArr = {wi6.M0(2131747410, null), wi6.M0(2131751723, null)};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 5);
        j.L = charSequenceArr;
        j.K = iiVar;
        vk4Var.M.showDialog(j);
    }
}
