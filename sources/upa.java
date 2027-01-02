// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class upa implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ kxc c;

    public /* synthetic */ upa(bta btaVar, kxc kxcVar, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = kxcVar;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        kxc kxcVar = this.c;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                i4h.w(btaVar.getContext(), "https://fragment.com/gift/" + kxcVar.slug, false);
                break;
            default:
                o11 h = bfVar.h(-1, true, true);
                h.d();
                lje ljeVar = new lje();
                ljeVar.stargift = btaVar.u1();
                ljeVar.resell_amount = xci.b(0L);
                ConnectionsManager.getInstance(btaVar.a).sendRequest(ljeVar, new k58((Object) btaVar, (Object) h, (Object) kxcVar, (byte) 19));
                break;
        }
    }
}
