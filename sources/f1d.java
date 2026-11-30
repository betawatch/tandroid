// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class f1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i1d b;
    public final /* synthetic */ h1d c;

    public /* synthetic */ f1d(i1d i1dVar, h1d h1dVar, byte b) {
        this.a = b;
        this.b = i1dVar;
        this.c = h1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h1d h1dVar = this.c;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                if (((h1d) i1dVar.c) == h1dVar) {
                    i1dVar.d = null;
                    i1dVar.s(h1dVar);
                    break;
                }
                break;
            case 1:
                if (((h1d) i1dVar.c) == h1dVar) {
                    f1d f1dVar = (f1d) i1dVar.d;
                    if (f1dVar != null) {
                        gl.r(f1dVar);
                        i1dVar.d = null;
                    }
                    int i = h1dVar.d;
                    if (i != 0) {
                        f1d f1dVar2 = new f1d(i1dVar, h1dVar, (byte) 2);
                        i1dVar.e = f1dVar2;
                        gl.e3(f1dVar2, 20000L);
                        qt2 qt2Var = h1dVar.a;
                        ((ConnectionsManager) qt2Var.b).checkWebProxyInternal(h1dVar.b, i, new g1d(i1dVar, h1dVar));
                        break;
                    } else {
                        i1dVar.s(h1dVar);
                        break;
                    }
                }
                break;
            default:
                if (((h1d) i1dVar.c) == h1dVar) {
                    i1dVar.e = null;
                    i1dVar.s(h1dVar);
                    break;
                }
                break;
        }
    }
}
