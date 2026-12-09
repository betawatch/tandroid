// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e3d implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i3d b;

    public /* synthetic */ e3d(i3d i3dVar, byte b) {
        this.a = b;
        this.b = i3dVar;
    }

    @Override // glc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        i3d i3dVar = this.b;
        switch (b) {
            case 0:
                i3dVar.f0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!i3dVar.isFinished && (n7Var = i3dVar.O) != null) {
                    if (user != null) {
                        bm.w1(n7Var);
                        i3dVar.m0(null, user);
                        break;
                    } else {
                        bm.f3(new f3d(i3dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
