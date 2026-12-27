// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class q5f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t5f b;
    public final /* synthetic */ s5f c;

    public /* synthetic */ q5f(t5f t5fVar, s5f s5fVar, byte b) {
        this.a = b;
        this.b = t5fVar;
        this.c = s5fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s5f s5fVar = this.c;
        t5f t5fVar = this.b;
        switch (b) {
            case 0:
                if (((s5f) t5fVar.c) == s5fVar) {
                    t5fVar.d = null;
                    t5fVar.l(s5fVar);
                    break;
                }
                break;
            case 1:
                if (((s5f) t5fVar.c) == s5fVar) {
                    q5f q5fVar = (q5f) t5fVar.d;
                    if (q5fVar != null) {
                        an.r(q5fVar);
                        t5fVar.d = null;
                    }
                    int i = s5fVar.d;
                    if (i != 0) {
                        q5f q5fVar2 = new q5f(t5fVar, s5fVar, (byte) 2);
                        t5fVar.e = q5fVar2;
                        an.i3(q5fVar2, 20000L);
                        oq2 oq2Var = s5fVar.a;
                        ((ConnectionsManager) oq2Var.b).checkWebProxyInternal(s5fVar.b, i, new r5f(t5fVar, s5fVar));
                        break;
                    } else {
                        t5fVar.l(s5fVar);
                        break;
                    }
                }
                break;
            default:
                if (((s5f) t5fVar.c) == s5fVar) {
                    t5fVar.e = null;
                    t5fVar.l(s5fVar);
                    break;
                }
                break;
        }
    }
}
