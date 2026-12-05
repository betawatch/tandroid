// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class p6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s6d b;
    public final /* synthetic */ r6d c;

    public /* synthetic */ p6d(s6d s6dVar, r6d r6dVar, byte b) {
        this.a = b;
        this.b = s6dVar;
        this.c = r6dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r6d r6dVar = this.c;
        s6d s6dVar = this.b;
        switch (b) {
            case 0:
                if (((r6d) s6dVar.c) == r6dVar) {
                    s6dVar.d = null;
                    s6dVar.p(r6dVar);
                    break;
                }
                break;
            case 1:
                if (((r6d) s6dVar.c) == r6dVar) {
                    p6d p6dVar = (p6d) s6dVar.d;
                    if (p6dVar != null) {
                        pl.r(p6dVar);
                        s6dVar.d = null;
                    }
                    int i = r6dVar.d;
                    if (i != 0) {
                        p6d p6dVar2 = new p6d(s6dVar, r6dVar, (byte) 2);
                        s6dVar.e = p6dVar2;
                        pl.f3(p6dVar2, 20000L);
                        dv2 dv2Var = r6dVar.a;
                        ((ConnectionsManager) dv2Var.b).checkWebProxyInternal(r6dVar.b, i, new q6d(s6dVar, r6dVar));
                        break;
                    } else {
                        s6dVar.p(r6dVar);
                        break;
                    }
                }
                break;
            default:
                if (((r6d) s6dVar.c) == r6dVar) {
                    s6dVar.e = null;
                    s6dVar.p(r6dVar);
                    break;
                }
                break;
        }
    }
}
