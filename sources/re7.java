// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class re7 extends zq {
    public final /* synthetic */ xe7 c;

    public re7(xe7 xe7Var) {
        this.c = xe7Var;
    }

    @Override // zq
    public final int i(int i) {
        xe7 xe7Var = this.c;
        ne7 ne7Var = xe7Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = ne7Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (ne7Var.I() != null || ne7Var.Y != null) {
            i = i2;
        }
        qe7 qe7Var = xe7Var.d;
        qe7Var.z1();
        return qe7Var.R.get(i);
    }
}
