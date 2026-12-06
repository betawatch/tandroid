// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class l97 extends k97 {
    public final /* synthetic */ byte u3;
    public final /* synthetic */ o97 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l97(o97 o97Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.v3 = o97Var;
        this.u3 = i2;
    }

    @Override // k97
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.u3 == 2) {
            this.v3.b(this);
        }
    }

    @Override // k97
    public final boolean o5() {
        if (this.v3.k) {
            return false;
        }
        return super.o5();
    }
}
