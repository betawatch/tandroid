// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ji4 extends nle {
    public final /* synthetic */ oi4 a;

    public ji4(oi4 oi4Var) {
        this.a = oi4Var;
    }

    @Override // nle
    public final boolean b(int i, int i2) {
        oi4 oi4Var = this.a;
        mi4 mi4Var = (mi4) oi4Var.g3.get(i);
        mi4 mi4Var2 = (mi4) oi4Var.f3.get(i2);
        if (!mi4Var.b(mi4Var2)) {
            return false;
        }
        byte b = mi4Var.d;
        if (b != 4) {
            return b == 6 ? mi4Var.c.equals(mi4Var2.c) : b == 7;
        }
        TLObject tLObject = mi4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = mi4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = mi4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // nle
    public final int c() {
        return this.a.f3.size();
    }

    @Override // nle
    public final int d() {
        return this.a.g3.size();
    }
}
