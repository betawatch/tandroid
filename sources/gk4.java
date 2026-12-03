// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gk4 extends rpe {
    public final /* synthetic */ lk4 a;

    public gk4(lk4 lk4Var) {
        this.a = lk4Var;
    }

    @Override // rpe
    public final boolean b(int i, int i2) {
        lk4 lk4Var = this.a;
        jk4 jk4Var = (jk4) lk4Var.g3.get(i);
        jk4 jk4Var2 = (jk4) lk4Var.f3.get(i2);
        if (!jk4Var.b(jk4Var2)) {
            return false;
        }
        byte b = jk4Var.d;
        if (b != 4) {
            return b == 6 ? jk4Var.c.equals(jk4Var2.c) : b == 7;
        }
        TLObject tLObject = jk4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = jk4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = jk4Var2.f;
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
