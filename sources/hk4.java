// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hk4 extends rpe {
    public final /* synthetic */ mk4 a;

    public hk4(mk4 mk4Var) {
        this.a = mk4Var;
    }

    @Override // rpe
    public final boolean b(int i, int i2) {
        mk4 mk4Var = this.a;
        kk4 kk4Var = (kk4) mk4Var.g3.get(i);
        kk4 kk4Var2 = (kk4) mk4Var.f3.get(i2);
        if (!kk4Var.b(kk4Var2)) {
            return false;
        }
        byte b = kk4Var.d;
        if (b != 4) {
            return b == 6 ? kk4Var.c.equals(kk4Var2.c) : b == 7;
        }
        TLObject tLObject = kk4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = kk4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = kk4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // rpe
    public final int c() {
        return this.a.f3.size();
    }

    @Override // rpe
    public final int d() {
        return this.a.g3.size();
    }
}
