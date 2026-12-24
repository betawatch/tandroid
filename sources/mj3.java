// default package

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class mj3 implements z0d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mj3(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // z0d
    public final void run() {
        switch (this.a) {
            case 0:
                rj3 rj3Var = (rj3) this.c;
                long j = this.b;
                synchronized (rj3Var) {
                    while (rj3Var.h.d() < rj3Var.h.c && rj3Var.i.f() <= j) {
                        k7c k7cVar = rj3Var.h;
                        ArrayDeque arrayDeque = k7cVar.b;
                        alf.q(!arrayDeque.isEmpty());
                        k7cVar.a.add((u95) arrayDeque.remove());
                        rj3Var.i.k();
                        long k = rj3Var.j.k();
                        if (k != -1) {
                            GLES30.glDeleteSync(k);
                        }
                        q2e.d();
                    }
                    rj3Var.c();
                }
                return;
            case 1:
                ak3 ak3Var = (ak3) this.c;
                long j2 = this.b;
                sq4 sq4Var = ak3Var.k;
                n95 n95Var = ak3Var.c;
                ConcurrentLinkedQueue concurrentLinkedQueue = sq4Var.k;
                sq4Var.h.h();
                if (sq4Var.o == null) {
                    alf.q(!sq4Var.p);
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    rcc rccVar = (rcc) concurrentLinkedQueue.remove();
                    sq4Var.i(n95Var, rccVar.a, rccVar.b, j2);
                    if (concurrentLinkedQueue.isEmpty() && sq4Var.t) {
                        rq2 rq2Var = sq4Var.w;
                        rq2Var.getClass();
                        rq2Var.z();
                        sq4Var.t = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                sq4 sq4Var2 = (sq4) this.c;
                long j3 = this.b;
                s25 s25Var = sq4Var2.m;
                k7c k7cVar2 = sq4Var2.l;
                alf.q(sq4Var2.o != null);
                while (k7cVar2.d() < k7cVar2.c && s25Var.f() <= j3) {
                    ArrayDeque arrayDeque2 = k7cVar2.b;
                    alf.q(!arrayDeque2.isEmpty());
                    k7cVar2.a.add((u95) arrayDeque2.remove());
                    s25Var.k();
                    long k2 = sq4Var2.n.k();
                    if (k2 != -1) {
                        GLES30.glDeleteSync(k2);
                    }
                    q2e.d();
                    sq4Var2.u.J();
                }
                return;
        }
    }
}
