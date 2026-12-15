// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nl4 extends fue {
    public final /* synthetic */ sl4 a;

    public nl4(sl4 sl4Var) {
        this.a = sl4Var;
    }

    @Override // fue
    public final boolean b(int i, int i2) {
        sl4 sl4Var = this.a;
        ql4 ql4Var = (ql4) sl4Var.h3.get(i);
        ql4 ql4Var2 = (ql4) sl4Var.g3.get(i2);
        if (!ql4Var.b(ql4Var2)) {
            return false;
        }
        byte b = ql4Var.d;
        if (b != 4) {
            return b == 6 ? ql4Var.c.equals(ql4Var2.c) : b == 7;
        }
        TLObject tLObject = ql4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = ql4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = ql4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // fue
    public final int c() {
        return this.a.g3.size();
    }

    @Override // fue
    public final int d() {
        return this.a.h3.size();
    }
}
