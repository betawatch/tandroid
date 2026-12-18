// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm3 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;

    public /* synthetic */ cm3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3Var.T1 = (Long) obj;
                bp3Var.z5();
                break;
            default:
                bp3Var.y4((TL_account.TL_birthday) obj);
                break;
        }
    }
}
