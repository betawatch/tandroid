// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class da7 extends ca7 {
    public final /* synthetic */ byte u3;
    public final /* synthetic */ ga7 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public da7(ga7 ga7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.v3 = ga7Var;
        this.u3 = i2;
    }

    @Override // ca7
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.u3 == 2) {
            this.v3.b(this);
        }
    }

    @Override // ca7
    public final boolean p5() {
        if (this.v3.k) {
            return false;
        }
        return super.p5();
    }
}
