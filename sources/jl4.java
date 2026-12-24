// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jl4 extends hxe {
    public final /* synthetic */ ol4 a;

    public jl4(ol4 ol4Var) {
        this.a = ol4Var;
    }

    @Override // hxe
    public final boolean b(int i, int i2) {
        ol4 ol4Var = this.a;
        ml4 ml4Var = (ml4) ol4Var.g3.get(i);
        ml4 ml4Var2 = (ml4) ol4Var.f3.get(i2);
        if (!ml4Var.b(ml4Var2)) {
            return false;
        }
        byte b = ml4Var.d;
        if (b != 4) {
            return b == 6 ? ml4Var.c.equals(ml4Var2.c) : b == 7;
        }
        TLObject tLObject = ml4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = ml4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = ml4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // hxe
    public final int c() {
        return this.a.f3.size();
    }

    @Override // hxe
    public final int d() {
        return this.a.g3.size();
    }
}
