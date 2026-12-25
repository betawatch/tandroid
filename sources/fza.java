// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fza implements bxa {
    public final /* synthetic */ a1b a;

    public fza(a1b a1bVar) {
        this.a = a1bVar;
    }

    @Override // bxa
    public final void a(TLRPC.WebPage webPage, qh7 qh7Var) {
        a1b a1bVar = this.a;
        l24.E0(a1bVar.k1, qh7Var, a1bVar.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // bxa
    public final boolean b() {
        return !this.a.r1;
    }

    @Override // bxa
    public final void c(String str, boolean z) {
        a1b a1bVar = this.a;
        e eVar = a1bVar.k1;
        if (!z) {
            a1bVar.e1(str);
            return;
        }
        h01 j = k09.j(eVar.getParentActivity(), false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {uo6.M0(2131747382, "Open"), uo6.M0(2131751690, "Copy")};
        jj jjVar = new jj((Object) this, (Object) str, (byte) 13);
        j.O = charSequenceArr;
        j.N = jjVar;
        eVar.showDialog(j);
    }
}
