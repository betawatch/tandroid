// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oya implements lwa {
    public final /* synthetic */ m0b a;

    public oya(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override // lwa
    public final void a(TLRPC.WebPage webPage, ug7 ug7Var) {
        m0b m0bVar = this.a;
        f14.D0(m0bVar.i1, ug7Var, m0bVar.e1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // lwa
    public final boolean b() {
        return !this.a.p1;
    }

    @Override // lwa
    public final void c(String str, boolean z) {
        m0b m0bVar = this.a;
        e eVar = m0bVar.i1;
        if (!z) {
            m0bVar.d1(str);
            return;
        }
        jz0 i = wz8.i(eVar.getParentActivity(), false, 1, null);
        i.R = str;
        i.S = false;
        CharSequence[] charSequenceArr = {on6.M0(2131747423, "Open"), on6.M0(2131751726, "Copy")};
        ji jiVar = new ji((Object) this, (Object) str, (byte) 13);
        i.O = charSequenceArr;
        i.N = jiVar;
        eVar.showDialog(i);
    }
}
