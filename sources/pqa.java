// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pqa implements hoa {
    public final /* synthetic */ nsa a;

    public pqa(nsa nsaVar) {
        this.a = nsaVar;
    }

    @Override // hoa
    public final void a(TLRPC.WebPage webPage, xa7 xa7Var) {
        nsa nsaVar = this.a;
        hy3.D0(nsaVar.y1, xa7Var, nsaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // hoa
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // hoa
    public final void c(String str, boolean z) {
        nsa nsaVar = this.a;
        e eVar = nsaVar.y1;
        if (!z) {
            nsaVar.c1(str);
            return;
        }
        vy0 i = zs8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {fi6.M0(2131747459, "Open"), fi6.M0(2131751726, "Copy")};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = iiVar;
        eVar.showDialog(i);
    }
}
