// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cb7 extends bb7 {
    public final /* synthetic */ byte v3;
    public final /* synthetic */ fb7 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cb7(fb7 fb7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.w3 = fb7Var;
        this.v3 = i2;
    }

    @Override // bb7
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.v3 == 2) {
            this.w3.b(this);
        }
    }

    @Override // bb7
    public final boolean r5() {
        if (this.w3.k) {
            return false;
        }
        return super.r5();
    }
}
