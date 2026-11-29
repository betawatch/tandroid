// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class si4 extends eme {
    public final /* synthetic */ xi4 a;

    public si4(xi4 xi4Var) {
        this.a = xi4Var;
    }

    @Override // eme
    public final boolean b(int i, int i2) {
        xi4 xi4Var = this.a;
        vi4 vi4Var = (vi4) xi4Var.g3.get(i);
        vi4 vi4Var2 = (vi4) xi4Var.f3.get(i2);
        if (!vi4Var.b(vi4Var2)) {
            return false;
        }
        byte b = vi4Var.d;
        if (b != 4) {
            return b == 6 ? vi4Var.c.equals(vi4Var2.c) : b == 7;
        }
        TLObject tLObject = vi4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = vi4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = vi4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // eme
    public final int c() {
        return this.a.f3.size();
    }

    @Override // eme
    public final int d() {
        return this.a.g3.size();
    }
}
