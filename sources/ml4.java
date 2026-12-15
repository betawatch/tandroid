// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ml4 extends bue {
    public final /* synthetic */ rl4 a;

    public ml4(rl4 rl4Var) {
        this.a = rl4Var;
    }

    @Override // bue
    public final boolean b(int i, int i2) {
        rl4 rl4Var = this.a;
        pl4 pl4Var = (pl4) rl4Var.h3.get(i);
        pl4 pl4Var2 = (pl4) rl4Var.g3.get(i2);
        if (!pl4Var.b(pl4Var2)) {
            return false;
        }
        byte b = pl4Var.d;
        if (b != 4) {
            return b == 6 ? pl4Var.c.equals(pl4Var2.c) : b == 7;
        }
        TLObject tLObject = pl4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = pl4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = pl4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // bue
    public final int c() {
        return this.a.g3.size();
    }

    @Override // bue
    public final int d() {
        return this.a.h3.size();
    }
}
