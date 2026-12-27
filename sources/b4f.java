// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class b4f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e4f b;
    public final /* synthetic */ d4f c;

    public /* synthetic */ b4f(e4f e4fVar, d4f d4fVar, byte b) {
        this.a = b;
        this.b = e4fVar;
        this.c = d4fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d4f d4fVar = this.c;
        e4f e4fVar = this.b;
        switch (b) {
            case 0:
                if (((d4f) e4fVar.c) == d4fVar) {
                    e4fVar.d = null;
                    e4fVar.l(d4fVar);
                    break;
                }
                break;
            case 1:
                if (((d4f) e4fVar.c) == d4fVar) {
                    b4f b4fVar = (b4f) e4fVar.d;
                    if (b4fVar != null) {
                        an.r(b4fVar);
                        e4fVar.d = null;
                    }
                    int i = d4fVar.d;
                    if (i != 0) {
                        b4f b4fVar2 = new b4f(e4fVar, d4fVar, (byte) 2);
                        e4fVar.e = b4fVar2;
                        an.i3(b4fVar2, 20000L);
                        nq2 nq2Var = d4fVar.a;
                        ((ConnectionsManager) nq2Var.b).checkWebProxyInternal(d4fVar.b, i, new c4f(e4fVar, d4fVar));
                        break;
                    } else {
                        e4fVar.l(d4fVar);
                        break;
                    }
                }
                break;
            default:
                if (((d4f) e4fVar.c) == d4fVar) {
                    e4fVar.e = null;
                    e4fVar.l(d4fVar);
                    break;
                }
                break;
        }
    }
}
