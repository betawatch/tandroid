// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sk4 extends hre {
    public final /* synthetic */ xk4 a;

    public sk4(xk4 xk4Var) {
        this.a = xk4Var;
    }

    @Override // hre
    public final boolean b(int i, int i2) {
        xk4 xk4Var = this.a;
        vk4 vk4Var = (vk4) xk4Var.g3.get(i);
        vk4 vk4Var2 = (vk4) xk4Var.f3.get(i2);
        if (!vk4Var.b(vk4Var2)) {
            return false;
        }
        byte b = vk4Var.d;
        if (b != 4) {
            return b == 6 ? vk4Var.c.equals(vk4Var2.c) : b == 7;
        }
        TLObject tLObject = vk4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = vk4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = vk4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // hre
    public final int c() {
        return this.a.f3.size();
    }

    @Override // hre
    public final int d() {
        return this.a.g3.size();
    }
}
