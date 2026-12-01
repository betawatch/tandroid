// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class nj4 extends toe {
    public final /* synthetic */ sj4 a;

    public nj4(sj4 sj4Var) {
        this.a = sj4Var;
    }

    @Override // toe
    public final boolean b(int i, int i2) {
        sj4 sj4Var = this.a;
        qj4 qj4Var = (qj4) sj4Var.g3.get(i);
        qj4 qj4Var2 = (qj4) sj4Var.f3.get(i2);
        if (!qj4Var.b(qj4Var2)) {
            return false;
        }
        byte b = qj4Var.d;
        if (b != 4) {
            return b == 6 ? qj4Var.c.equals(qj4Var2.c) : b == 7;
        }
        TLObject tLObject = qj4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = qj4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = qj4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // toe
    public final int c() {
        return this.a.f3.size();
    }

    @Override // toe
    public final int d() {
        return this.a.g3.size();
    }
}
