// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ogd implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tgd b;

    public /* synthetic */ ogd(tgd tgdVar, byte b) {
        this.a = b;
        this.b = tgdVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        tgd tgdVar = this.b;
        switch (b) {
            case 0:
                tgdVar.m0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!tgdVar.isFinished && (n7Var = tgdVar.R) != null) {
                    if (user != null) {
                        cn.x1(n7Var);
                        tgdVar.t0(null, user);
                        break;
                    } else {
                        cn.g3(new pgd(tgdVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
