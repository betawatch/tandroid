// default package

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class cj3 implements pie {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cj3(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // pie
    public final void run() {
        switch (this.a) {
            case 0:
                hj3 hj3Var = (hj3) this.c;
                long j = this.b;
                synchronized (hj3Var) {
                    while (hj3Var.h.d() < hj3Var.h.c && hj3Var.i.f() <= j) {
                        fpd fpdVar = hj3Var.h;
                        ArrayDeque arrayDeque = fpdVar.b;
                        v2h.q(!arrayDeque.isEmpty());
                        fpdVar.a.add((n95) arrayDeque.remove());
                        hj3Var.i.k();
                        long k = hj3Var.j.k();
                        if (k != -1) {
                            GLES30.glDeleteSync(k);
                        }
                        qkf.d();
                    }
                    hj3Var.c();
                }
                return;
            case 1:
                qj3 qj3Var = (qj3) this.c;
                long j2 = this.b;
                iq4 iq4Var = qj3Var.k;
                g95 g95Var = qj3Var.c;
                ConcurrentLinkedQueue concurrentLinkedQueue = iq4Var.k;
                iq4Var.h.h();
                if (iq4Var.o == null) {
                    v2h.q(!iq4Var.p);
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    iud iudVar = (iud) concurrentLinkedQueue.remove();
                    iq4Var.i(g95Var, iudVar.a, iudVar.b, j2);
                    if (concurrentLinkedQueue.isEmpty() && iq4Var.t) {
                        iq2 iq2Var = iq4Var.w;
                        iq2Var.getClass();
                        iq2Var.w();
                        iq4Var.t = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                iq4 iq4Var2 = (iq4) this.c;
                long j3 = this.b;
                l25 l25Var = iq4Var2.m;
                fpd fpdVar2 = iq4Var2.l;
                v2h.q(iq4Var2.o != null);
                while (fpdVar2.d() < fpdVar2.c && l25Var.f() <= j3) {
                    ArrayDeque arrayDeque2 = fpdVar2.b;
                    v2h.q(!arrayDeque2.isEmpty());
                    fpdVar2.a.add((n95) arrayDeque2.remove());
                    l25Var.k();
                    long k2 = iq4Var2.n.k();
                    if (k2 != -1) {
                        GLES30.glDeleteSync(k2);
                    }
                    qkf.d();
                    iq4Var2.u.C();
                }
                return;
        }
    }
}
