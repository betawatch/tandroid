// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class q7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7d b;
    public final /* synthetic */ s7d c;

    public /* synthetic */ q7d(t7d t7dVar, s7d s7dVar, byte b) {
        this.a = b;
        this.b = t7dVar;
        this.c = s7dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s7d s7dVar = this.c;
        t7d t7dVar = this.b;
        switch (b) {
            case 0:
                if (((s7d) t7dVar.b) == s7dVar) {
                    t7dVar.c = null;
                    t7dVar.g(s7dVar);
                    break;
                }
                break;
            case 1:
                if (((s7d) t7dVar.b) == s7dVar) {
                    q7d q7dVar = (q7d) t7dVar.c;
                    if (q7dVar != null) {
                        bm.r(q7dVar);
                        t7dVar.c = null;
                    }
                    int i = s7dVar.d;
                    if (i != 0) {
                        q7d q7dVar2 = new q7d(t7dVar, s7dVar, (byte) 2);
                        t7dVar.d = q7dVar2;
                        bm.g3(q7dVar2, 20000L);
                        nv2 nv2Var = s7dVar.a;
                        ((ConnectionsManager) nv2Var.b).checkWebProxyInternal(s7dVar.b, i, new r7d(t7dVar, s7dVar));
                        break;
                    } else {
                        t7dVar.g(s7dVar);
                        break;
                    }
                }
                break;
            default:
                if (((s7d) t7dVar.b) == s7dVar) {
                    t7dVar.d = null;
                    t7dVar.g(s7dVar);
                    break;
                }
                break;
        }
    }
}
