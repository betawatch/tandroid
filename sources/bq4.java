// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bq4 extends uqg {
    public final /* synthetic */ gq4 a;

    public bq4(gq4 gq4Var) {
        this.a = gq4Var;
    }

    @Override // uqg
    public final boolean b(int i, int i2) {
        gq4 gq4Var = this.a;
        eq4 eq4Var = (eq4) gq4Var.j3.get(i);
        eq4 eq4Var2 = (eq4) gq4Var.i3.get(i2);
        if (!eq4Var.b(eq4Var2)) {
            return false;
        }
        byte b = eq4Var.d;
        if (b != 4) {
            return b == 6 ? eq4Var.c.equals(eq4Var2.c) : b == 7;
        }
        TLObject tLObject = eq4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = eq4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = eq4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // uqg
    public final int c() {
        return this.a.i3.size();
    }

    @Override // uqg
    public final int d() {
        return this.a.j3.size();
    }
}
