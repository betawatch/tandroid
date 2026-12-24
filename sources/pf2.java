// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf2 implements gt4 {
    public final /* synthetic */ eg2 a;

    public /* synthetic */ pf2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    @Override // gt4
    public final boolean run() {
        TLRPC.Message message;
        sp5 sp5Var;
        eg2 eg2Var = this.a;
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var == null || (message = fi7Var.k) == null) {
            return false;
        }
        if (fi7Var.D != 29 || ((sp5Var = eg2Var.d6) != null && sp5Var.i)) {
            return (message.noforwards && !fi7.o3(message)) || eg2Var.W5.e5() || eg2Var.W5.H2();
        }
        return true;
    }
}
