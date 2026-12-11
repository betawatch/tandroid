// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gpa implements yma {
    public final /* synthetic */ era a;

    public gpa(era eraVar) {
        this.a = eraVar;
    }

    @Override // yma
    public final void a(TLRPC.WebPage webPage, ca7 ca7Var) {
        era eraVar = this.a;
        tx3.D0(eraVar.y1, ca7Var, eraVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // yma
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // yma
    public final void c(String str, boolean z) {
        era eraVar = this.a;
        e eVar = eraVar.y1;
        if (!z) {
            eraVar.c1(str);
            return;
        }
        vy0 i = zr8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {jh6.M0(2131747475, "Open"), jh6.M0(2131751726, "Copy")};
        hi hiVar = new hi((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = hiVar;
        eVar.showDialog(i);
    }
}
