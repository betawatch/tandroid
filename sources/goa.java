// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class goa implements xla {
    public final /* synthetic */ bqa a;

    public goa(bqa bqaVar) {
        this.a = bqaVar;
    }

    @Override // xla
    public final void a(TLRPC.WebPage webPage, e97 e97Var) {
        bqa bqaVar = this.a;
        nx3.D0(bqaVar.y1, e97Var, bqaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // xla
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // xla
    public final void c(String str, boolean z) {
        bqa bqaVar = this.a;
        e eVar = bqaVar.y1;
        if (!z) {
            bqaVar.c1(str);
            return;
        }
        ly0 i = xq8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {ag6.M0(2131747491, "Open"), ag6.M0(2131751724, "Copy")};
        wh whVar = new wh((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = whVar;
        eVar.showDialog(i);
    }
}
