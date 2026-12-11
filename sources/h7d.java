// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class h7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k7d b;
    public final /* synthetic */ j7d c;

    public /* synthetic */ h7d(k7d k7dVar, j7d j7dVar, byte b) {
        this.a = b;
        this.b = k7dVar;
        this.c = j7dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j7d j7dVar = this.c;
        k7d k7dVar = this.b;
        switch (b) {
            case 0:
                if (((j7d) k7dVar.b) == j7dVar) {
                    k7dVar.c = null;
                    k7dVar.g(j7dVar);
                    break;
                }
                break;
            case 1:
                if (((j7d) k7dVar.b) == j7dVar) {
                    h7d h7dVar = (h7d) k7dVar.c;
                    if (h7dVar != null) {
                        am.r(h7dVar);
                        k7dVar.c = null;
                    }
                    int i = j7dVar.d;
                    if (i != 0) {
                        h7d h7dVar2 = new h7d(k7dVar, j7dVar, (byte) 2);
                        k7dVar.d = h7dVar2;
                        am.g3(h7dVar2, 20000L);
                        lv2 lv2Var = j7dVar.a;
                        ((ConnectionsManager) lv2Var.b).checkWebProxyInternal(j7dVar.b, i, new i7d(k7dVar, j7dVar));
                        break;
                    } else {
                        k7dVar.g(j7dVar);
                        break;
                    }
                }
                break;
            default:
                if (((j7d) k7dVar.b) == j7dVar) {
                    k7dVar.d = null;
                    k7dVar.g(j7dVar);
                    break;
                }
                break;
        }
    }
}
