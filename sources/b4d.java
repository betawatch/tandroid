// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class b4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e4d b;
    public final /* synthetic */ d4d c;

    public /* synthetic */ b4d(e4d e4dVar, d4d d4dVar, byte b) {
        this.a = b;
        this.b = e4dVar;
        this.c = d4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d4d d4dVar = this.c;
        e4d e4dVar = this.b;
        switch (b) {
            case 0:
                if (((d4d) e4dVar.c) == d4dVar) {
                    e4dVar.d = null;
                    e4dVar.p(d4dVar);
                    break;
                }
                break;
            case 1:
                if (((d4d) e4dVar.c) == d4dVar) {
                    b4d b4dVar = (b4d) e4dVar.d;
                    if (b4dVar != null) {
                        gl.r(b4dVar);
                        e4dVar.d = null;
                    }
                    int i = d4dVar.d;
                    if (i != 0) {
                        b4d b4dVar2 = new b4d(e4dVar, d4dVar, (byte) 2);
                        e4dVar.e = b4dVar2;
                        gl.e3(b4dVar2, 20000L);
                        ku2 ku2Var = d4dVar.a;
                        ((ConnectionsManager) ku2Var.b).checkWebProxyInternal(d4dVar.b, i, new c4d(e4dVar, d4dVar));
                        break;
                    } else {
                        e4dVar.p(d4dVar);
                        break;
                    }
                }
                break;
            default:
                if (((d4d) e4dVar.c) == d4dVar) {
                    e4dVar.e = null;
                    e4dVar.p(d4dVar);
                    break;
                }
                break;
        }
    }
}
