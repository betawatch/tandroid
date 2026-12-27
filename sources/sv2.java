// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class sv2 extends kj0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // kj0
    public final void e() {
        for (rv2 rv2Var : this.i.values()) {
            rv2Var.a.d(rv2Var.b);
        }
    }

    @Override // kj0
    public final void g() {
        for (rv2 rv2Var : this.i.values()) {
            rv2Var.a.f(rv2Var.b);
        }
    }

    @Override // kj0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((rv2) it.next()).a.k();
        }
    }

    @Override // kj0
    public void q() {
        HashMap hashMap = this.i;
        for (rv2 rv2Var : hashMap.values()) {
            kj0 kj0Var = rv2Var.a;
            qv2 qv2Var = rv2Var.c;
            kj0Var.p(rv2Var.b);
            kj0Var.s(qv2Var);
            kj0Var.r(qv2Var);
        }
        hashMap.clear();
    }

    public abstract xc7 u(Integer num, xc7 xc7Var);

    public abstract void x(Integer num, kj0 kj0Var, awd awdVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [pv2, yc7] */
    public final void y(final Integer num, kj0 kj0Var) {
        HashMap hashMap = this.i;
        i4h.f(!hashMap.containsKey(num));
        ?? r1 = new yc7() { // from class: pv2
            @Override // yc7
            public final void a(kj0 kj0Var2, awd awdVar) {
                sv2.this.x(num, kj0Var2, awdVar);
            }
        };
        qv2 qv2Var = new qv2(this, num);
        hashMap.put(num, new rv2(kj0Var, r1, qv2Var));
        Handler handler = this.j;
        handler.getClass();
        kj0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) kj0Var.c.d;
        ad7 ad7Var = new ad7();
        ad7Var.a = handler;
        ad7Var.b = qv2Var;
        copyOnWriteArrayList.add(ad7Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = kj0Var.d.c;
        by3 by3Var = new by3();
        by3Var.a = handler2;
        by3Var.b = qv2Var;
        copyOnWriteArrayList2.add(by3Var);
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        qf3 qf3Var = this.h;
        qf3Var.getClass();
        kj0Var.l(r1, ex8Var, qf3Var);
        if (this.b.isEmpty()) {
            kj0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
