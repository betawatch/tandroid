// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class osa implements lqa {
    public final /* synthetic */ kua a;

    public osa(kua kuaVar) {
        this.a = kuaVar;
    }

    @Override // lqa
    public final void a(TLRPC.WebPage webPage, fc7 fc7Var) {
        kua kuaVar = this.a;
        ly3.E0(kuaVar.h1, fc7Var, kuaVar.d1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // lqa
    public final boolean b() {
        return !this.a.o1;
    }

    @Override // lqa
    public final void c(String str, boolean z) {
        kua kuaVar = this.a;
        e eVar = kuaVar.h1;
        if (!z) {
            kuaVar.e1(str);
            return;
        }
        ry0 j = vu8.j(eVar.getParentActivity(), false, 1, null);
        j.O = str;
        j.P = false;
        CharSequence[] charSequenceArr = {wi6.M0(2131747410, "Open"), wi6.M0(2131751723, "Copy")};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 13);
        j.L = charSequenceArr;
        j.K = iiVar;
        eVar.showDialog(j);
    }
}
