// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sqa implements koa {
    public final /* synthetic */ qsa a;

    public sqa(qsa qsaVar) {
        this.a = qsaVar;
    }

    @Override // koa
    public final void a(TLRPC.WebPage webPage, ab7 ab7Var) {
        qsa qsaVar = this.a;
        jy3.D0(qsaVar.y1, ab7Var, qsaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // koa
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // koa
    public final void c(String str, boolean z) {
        qsa qsaVar = this.a;
        e eVar = qsaVar.y1;
        if (!z) {
            qsaVar.c1(str);
            return;
        }
        vy0 i = ct8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {hi6.M0(2131747459, "Open"), hi6.M0(2131751726, "Copy")};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = iiVar;
        eVar.showDialog(i);
    }
}
