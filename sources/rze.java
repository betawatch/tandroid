// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rze implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vze b;

    public /* synthetic */ rze(vze vzeVar, byte b) {
        this.a = b;
        this.b = vzeVar;
    }

    @Override // ege
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        vze vzeVar = this.b;
        switch (b) {
            case 0:
                vzeVar.n0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!vzeVar.isFinished && (n7Var = vzeVar.R) != null) {
                    if (user != null) {
                        an.x1(n7Var);
                        vzeVar.u0(null, user);
                        break;
                    } else {
                        an.h3(new sze(vzeVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
