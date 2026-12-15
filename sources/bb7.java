// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bb7 extends ab7 {
    public final /* synthetic */ byte v3;
    public final /* synthetic */ eb7 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bb7(eb7 eb7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.w3 = eb7Var;
        this.v3 = i2;
    }

    @Override // ab7
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.v3 == 2) {
            this.w3.b(this);
        }
    }

    @Override // ab7
    public final boolean r5() {
        if (this.w3.k) {
            return false;
        }
        return super.r5();
    }
}
