// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cla implements uia {
    public final /* synthetic */ yma a;

    public cla(yma ymaVar) {
        this.a = ymaVar;
    }

    @Override // uia
    public final void a(TLRPC.WebPage webPage, a77 a77Var) {
        yma ymaVar = this.a;
        uv3.J0(ymaVar.y1, a77Var, ymaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // uia
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // uia
    public final void c(String str, boolean z) {
        yma ymaVar = this.a;
        e eVar = ymaVar.y1;
        if (!z) {
            ymaVar.Y0(str);
            return;
        }
        nx0 i = tn8.i(eVar.getParentActivity(), false, 1, null);
        i.P = str;
        i.Q = false;
        CharSequence[] charSequenceArr = {xd6.M0(2131747536, "Open"), xd6.M0(2131751724, "Copy")};
        oh ohVar = new oh((Object) this, (Object) str, (byte) 13);
        i.M = charSequenceArr;
        i.L = ohVar;
        eVar.showDialog(i);
    }
}
