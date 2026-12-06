// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uk4 extends mre {
    public final /* synthetic */ zk4 a;

    public uk4(zk4 zk4Var) {
        this.a = zk4Var;
    }

    @Override // mre
    public final boolean b(int i, int i2) {
        zk4 zk4Var = this.a;
        xk4 xk4Var = (xk4) zk4Var.h3.get(i);
        xk4 xk4Var2 = (xk4) zk4Var.g3.get(i2);
        if (!xk4Var.b(xk4Var2)) {
            return false;
        }
        byte b = xk4Var.d;
        if (b != 4) {
            return b == 6 ? xk4Var.c.equals(xk4Var2.c) : b == 7;
        }
        TLObject tLObject = xk4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = xk4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = xk4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // mre
    public final int c() {
        return this.a.g3.size();
    }

    @Override // mre
    public final int d() {
        return this.a.h3.size();
    }
}
