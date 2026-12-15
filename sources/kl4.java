// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kl4 extends rte {
    public final /* synthetic */ pl4 a;

    public kl4(pl4 pl4Var) {
        this.a = pl4Var;
    }

    @Override // rte
    public final boolean b(int i, int i2) {
        pl4 pl4Var = this.a;
        nl4 nl4Var = (nl4) pl4Var.h3.get(i);
        nl4 nl4Var2 = (nl4) pl4Var.g3.get(i2);
        if (!nl4Var.b(nl4Var2)) {
            return false;
        }
        byte b = nl4Var.d;
        if (b != 4) {
            return b == 6 ? nl4Var.c.equals(nl4Var2.c) : b == 7;
        }
        TLObject tLObject = nl4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = nl4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = nl4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // rte
    public final int c() {
        return this.a.g3.size();
    }

    @Override // rte
    public final int d() {
        return this.a.h3.size();
    }
}
