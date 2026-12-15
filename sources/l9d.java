// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class l9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o9d b;
    public final /* synthetic */ n9d c;

    public /* synthetic */ l9d(o9d o9dVar, n9d n9dVar, byte b) {
        this.a = b;
        this.b = o9dVar;
        this.c = n9dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n9d n9dVar = this.c;
        o9d o9dVar = this.b;
        switch (b) {
            case 0:
                if (((n9d) o9dVar.b) == n9dVar) {
                    o9dVar.c = null;
                    o9dVar.f(n9dVar);
                    break;
                }
                break;
            case 1:
                if (((n9d) o9dVar.b) == n9dVar) {
                    l9d l9dVar = (l9d) o9dVar.c;
                    if (l9dVar != null) {
                        bm.r(l9dVar);
                        o9dVar.c = null;
                    }
                    int i = n9dVar.d;
                    if (i != 0) {
                        l9d l9dVar2 = new l9d(o9dVar, n9dVar, (byte) 2);
                        o9dVar.d = l9dVar2;
                        bm.g3(l9dVar2, 20000L);
                        ff1 ff1Var = n9dVar.a;
                        ((ConnectionsManager) ff1Var.b).checkWebProxyInternal(n9dVar.b, i, new m9d(o9dVar, n9dVar));
                        break;
                    } else {
                        o9dVar.f(n9dVar);
                        break;
                    }
                }
                break;
            default:
                if (((n9d) o9dVar.b) == n9dVar) {
                    o9dVar.d = null;
                    o9dVar.f(n9dVar);
                    break;
                }
                break;
        }
    }
}
