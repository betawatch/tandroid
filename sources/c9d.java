// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class c9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9d b;
    public final /* synthetic */ e9d c;

    public /* synthetic */ c9d(f9d f9dVar, e9d e9dVar, byte b) {
        this.a = b;
        this.b = f9dVar;
        this.c = e9dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e9d e9dVar = this.c;
        f9d f9dVar = this.b;
        switch (b) {
            case 0:
                if (((e9d) f9dVar.b) == e9dVar) {
                    f9dVar.c = null;
                    f9dVar.f(e9dVar);
                    break;
                }
                break;
            case 1:
                if (((e9d) f9dVar.b) == e9dVar) {
                    c9d c9dVar = (c9d) f9dVar.c;
                    if (c9dVar != null) {
                        bm.r(c9dVar);
                        f9dVar.c = null;
                    }
                    int i = e9dVar.d;
                    if (i != 0) {
                        c9d c9dVar2 = new c9d(f9dVar, e9dVar, (byte) 2);
                        f9dVar.d = c9dVar2;
                        bm.g3(c9dVar2, 20000L);
                        ff1 ff1Var = e9dVar.a;
                        ((ConnectionsManager) ff1Var.b).checkWebProxyInternal(e9dVar.b, i, new d9d(f9dVar, e9dVar));
                        break;
                    } else {
                        f9dVar.f(e9dVar);
                        break;
                    }
                }
                break;
            default:
                if (((e9d) f9dVar.b) == e9dVar) {
                    f9dVar.d = null;
                    f9dVar.f(e9dVar);
                    break;
                }
                break;
        }
    }
}
