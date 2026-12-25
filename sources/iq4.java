// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class iq4 extends f6f {
    public final /* synthetic */ nq4 a;

    public iq4(nq4 nq4Var) {
        this.a = nq4Var;
    }

    @Override // f6f
    public final boolean b(int i, int i2) {
        nq4 nq4Var = this.a;
        lq4 lq4Var = (lq4) nq4Var.j3.get(i);
        lq4 lq4Var2 = (lq4) nq4Var.i3.get(i2);
        if (!lq4Var.b(lq4Var2)) {
            return false;
        }
        byte b = lq4Var.d;
        if (b != 4) {
            return b == 6 ? lq4Var.c.equals(lq4Var2.c) : b == 7;
        }
        TLObject tLObject = lq4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = lq4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = lq4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // f6f
    public final int c() {
        return this.a.i3.size();
    }

    @Override // f6f
    public final int d() {
        return this.a.j3.size();
    }
}
