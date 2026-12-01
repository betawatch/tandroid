// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ima implements aka {
    public final /* synthetic */ foa a;

    public ima(foa foaVar) {
        this.a = foaVar;
    }

    @Override // aka
    public final void a(TLRPC.WebPage webPage, z77 z77Var) {
        foa foaVar = this.a;
        rw3.D0(foaVar.y1, z77Var, foaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // aka
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // aka
    public final void c(String str, boolean z) {
        foa foaVar = this.a;
        e eVar = foaVar.y1;
        if (!z) {
            foaVar.Y0(str);
            return;
        }
        yx0 i = zo8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {ue6.M0(2131747534, "Open"), ue6.M0(2131751724, "Copy")};
        nh nhVar = new nh((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = nhVar;
        eVar.showDialog(i);
    }
}
