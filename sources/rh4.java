// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rh4 implements oha {
    public final /* synthetic */ sh4 a;

    public rh4(sh4 sh4Var) {
        this.a = sh4Var;
    }

    @Override // oha
    public final void a(TLRPC.WebPage webPage, y57 y57Var) {
        vh4 vh4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = vh4.t0;
        rv3.J0(vh4Var.M, y57Var, vh4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // oha
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override // oha
    public final void c(String str, boolean z) {
        vh4 vh4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = vh4.t0;
            vh4Var.g(str);
            return;
        }
        nx0 i = km8.i(vh4Var.L, false, 1, null);
        i.P = str;
        i.Q = false;
        CharSequence[] charSequenceArr = {sc6.M0(2131747536, null), sc6.M0(2131751724, null)};
        nh nhVar = new nh((Object) this, (Object) str, (byte) 5);
        i.M = charSequenceArr;
        i.L = nhVar;
        vh4Var.M.showDialog(i);
    }
}
