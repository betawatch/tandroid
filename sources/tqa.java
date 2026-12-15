// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tqa implements loa {
    public final /* synthetic */ rsa a;

    public tqa(rsa rsaVar) {
        this.a = rsaVar;
    }

    @Override // loa
    public final void a(TLRPC.WebPage webPage, bb7 bb7Var) {
        rsa rsaVar = this.a;
        ky3.D0(rsaVar.y1, bb7Var, rsaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // loa
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // loa
    public final void c(String str, boolean z) {
        rsa rsaVar = this.a;
        e eVar = rsaVar.y1;
        if (!z) {
            rsaVar.c1(str);
            return;
        }
        vy0 i = dt8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {ii6.M0(2131747459, "Open"), ii6.M0(2131751726, "Copy")};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = iiVar;
        eVar.showDialog(i);
    }
}
