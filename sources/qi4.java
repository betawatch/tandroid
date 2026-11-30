// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qi4 extends lne {
    public final /* synthetic */ vi4 a;

    public qi4(vi4 vi4Var) {
        this.a = vi4Var;
    }

    @Override // lne
    public final boolean b(int i, int i2) {
        vi4 vi4Var = this.a;
        ti4 ti4Var = (ti4) vi4Var.g3.get(i);
        ti4 ti4Var2 = (ti4) vi4Var.f3.get(i2);
        if (!ti4Var.b(ti4Var2)) {
            return false;
        }
        byte b = ti4Var.d;
        if (b != 4) {
            return b == 6 ? ti4Var.c.equals(ti4Var2.c) : b == 7;
        }
        TLObject tLObject = ti4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = ti4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = ti4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // lne
    public final int c() {
        return this.a.f3.size();
    }

    @Override // lne
    public final int d() {
        return this.a.g3.size();
    }
}
