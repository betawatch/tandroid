// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class eb7 extends db7 {
    public final /* synthetic */ byte v3;
    public final /* synthetic */ hb7 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public eb7(hb7 hb7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.w3 = hb7Var;
        this.v3 = i2;
    }

    @Override // db7
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.v3 == 2) {
            this.w3.b(this);
        }
    }

    @Override // db7
    public final boolean r5() {
        if (this.w3.k) {
            return false;
        }
        return super.r5();
    }
}
