// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class soa implements jma {
    public final /* synthetic */ oqa a;

    public soa(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override // jma
    public final void a(TLRPC.WebPage webPage, k97 k97Var) {
        oqa oqaVar = this.a;
        rx3.D0(oqaVar.y1, k97Var, oqaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // jma
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // jma
    public final void c(String str, boolean z) {
        oqa oqaVar = this.a;
        e eVar = oqaVar.y1;
        if (!z) {
            oqaVar.c1(str);
            return;
        }
        qy0 i = er8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {fg6.M0(2131747492, "Open"), fg6.M0(2131751725, "Copy")};
        ci ciVar = new ci((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = ciVar;
        eVar.showDialog(i);
    }
}
