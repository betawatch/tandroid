// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ep4 extends x4f {
    public final /* synthetic */ jp4 a;

    public ep4(jp4 jp4Var) {
        this.a = jp4Var;
    }

    @Override // x4f
    public final boolean b(int i, int i2) {
        jp4 jp4Var = this.a;
        hp4 hp4Var = (hp4) jp4Var.k3.get(i);
        hp4 hp4Var2 = (hp4) jp4Var.j3.get(i2);
        if (!hp4Var.b(hp4Var2)) {
            return false;
        }
        byte b = hp4Var.d;
        if (b != 4) {
            return b == 6 ? hp4Var.c.equals(hp4Var2.c) : b == 7;
        }
        TLObject tLObject = hp4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = hp4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = hp4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // x4f
    public final int c() {
        return this.a.j3.size();
    }

    @Override // x4f
    public final int d() {
        return this.a.k3.size();
    }
}
