// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aq4 extends jpg {
    public final /* synthetic */ fq4 a;

    public aq4(fq4 fq4Var) {
        this.a = fq4Var;
    }

    @Override // jpg
    public final boolean b(int i, int i2) {
        fq4 fq4Var = this.a;
        dq4 dq4Var = (dq4) fq4Var.j3.get(i);
        dq4 dq4Var2 = (dq4) fq4Var.i3.get(i2);
        if (!dq4Var.b(dq4Var2)) {
            return false;
        }
        byte b = dq4Var.d;
        if (b != 4) {
            return b == 6 ? dq4Var.c.equals(dq4Var2.c) : b == 7;
        }
        TLObject tLObject = dq4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = dq4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = dq4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // jpg
    public final int c() {
        return this.a.i3.size();
    }

    @Override // jpg
    public final int d() {
        return this.a.j3.size();
    }
}
