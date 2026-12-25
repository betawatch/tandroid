// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rh7 extends qh7 {
    public final /* synthetic */ byte C3;
    public final /* synthetic */ uh7 D3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public rh7(uh7 uh7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.D3 = uh7Var;
        this.C3 = i2;
    }

    @Override // qh7
    public final boolean B5() {
        if (this.D3.k) {
            return false;
        }
        return super.B5();
    }

    @Override // qh7
    public final void o0(TLRPC.User user) {
        super.o0(user);
        if (this.C3 == 2) {
            this.D3.b(this);
        }
    }
}
