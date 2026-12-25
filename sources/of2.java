// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class of2 implements et4 {
    public final /* synthetic */ dg2 a;

    public /* synthetic */ of2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    @Override // et4
    public final boolean run() {
        TLRPC.Message message;
        op5 op5Var;
        dg2 dg2Var = this.a;
        qh7 qh7Var = dg2Var.W5;
        if (qh7Var == null || (message = qh7Var.k) == null) {
            return false;
        }
        if (qh7Var.D != 29 || ((op5Var = dg2Var.d6) != null && op5Var.i)) {
            return (message.noforwards && !qh7.o3(message)) || dg2Var.W5.e5() || dg2Var.W5.H2();
        }
        return true;
    }
}
