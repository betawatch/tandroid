// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class j7g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m7g b;
    public final /* synthetic */ l7g c;

    public /* synthetic */ j7g(m7g m7gVar, l7g l7gVar, byte b) {
        this.a = b;
        this.b = m7gVar;
        this.c = l7gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l7g l7gVar = this.c;
        m7g m7gVar = this.b;
        switch (b) {
            case 0:
                if (((l7g) m7gVar.c) == l7gVar) {
                    m7gVar.d = null;
                    m7gVar.B(l7gVar);
                    break;
                }
                break;
            case 1:
                if (((l7g) m7gVar.c) == l7gVar) {
                    j7g j7gVar = (j7g) m7gVar.d;
                    if (j7gVar != null) {
                        pm.r(j7gVar);
                        m7gVar.d = null;
                    }
                    int i = l7gVar.d;
                    if (i != 0) {
                        j7g j7gVar2 = new j7g(m7gVar, l7gVar, (byte) 2);
                        m7gVar.e = j7gVar2;
                        pm.i3(j7gVar2, 20000L);
                        ql2 ql2Var = l7gVar.a;
                        ((ConnectionsManager) ql2Var.b).checkWebProxyInternal(l7gVar.b, i, new k7g(m7gVar, l7gVar));
                        break;
                    } else {
                        m7gVar.B(l7gVar);
                        break;
                    }
                }
                break;
            default:
                if (((l7g) m7gVar.c) == l7gVar) {
                    m7gVar.e = null;
                    m7gVar.B(l7gVar);
                    break;
                }
                break;
        }
    }
}
