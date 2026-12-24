// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f0b implements cya {
    public final /* synthetic */ a2b a;

    public f0b(a2b a2bVar) {
        this.a = a2bVar;
    }

    @Override // cya
    public final void a(TLRPC.WebPage webPage, fi7 fi7Var) {
        a2b a2bVar = this.a;
        n24.E0(a2bVar.k1, fi7Var, a2bVar.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // cya
    public final boolean b() {
        return !this.a.r1;
    }

    @Override // cya
    public final void c(String str, boolean z) {
        a2b a2bVar = this.a;
        e eVar = a2bVar.k1;
        if (!z) {
            a2bVar.e1(str);
            return;
        }
        i01 j = j19.j(eVar.getParentActivity(), false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {xo6.M0(2131747379, "Open"), xo6.M0(2131751690, "Copy")};
        jj jjVar = new jj((Object) this, (Object) str, (byte) 13);
        j.O = charSequenceArr;
        j.N = jjVar;
        eVar.showDialog(j);
    }
}
