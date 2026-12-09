// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class npa implements fna {
    public final /* synthetic */ kra a;

    public npa(kra kraVar) {
        this.a = kraVar;
    }

    @Override // fna
    public final void a(TLRPC.WebPage webPage, pa7 pa7Var) {
        kra kraVar = this.a;
        wx3.D0(kraVar.y1, pa7Var, kraVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // fna
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // fna
    public final void c(String str, boolean z) {
        kra kraVar = this.a;
        e eVar = kraVar.y1;
        if (!z) {
            kraVar.c1(str);
            return;
        }
        vy0 i = js8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {kh6.M0(2131747483, "Open"), kh6.M0(2131751725, "Copy")};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = iiVar;
        eVar.showDialog(i);
    }
}
