// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ima implements zja {
    public final /* synthetic */ eoa a;

    public ima(eoa eoaVar) {
        this.a = eoaVar;
    }

    @Override // zja
    public final void a(TLRPC.WebPage webPage, a87 a87Var) {
        eoa eoaVar = this.a;
        sw3.D0(eoaVar.y1, a87Var, eoaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // zja
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // zja
    public final void c(String str, boolean z) {
        eoa eoaVar = this.a;
        e eVar = eoaVar.y1;
        if (!z) {
            eoaVar.Y0(str);
            return;
        }
        yx0 i = yo8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {ve6.M0(2131747536, "Open"), ve6.M0(2131751724, "Copy")};
        nh nhVar = new nh((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = nhVar;
        eVar.showDialog(i);
    }
}
