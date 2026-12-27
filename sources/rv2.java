// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class rv2 extends kj0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // kj0
    public final void e() {
        for (qv2 qv2Var : this.i.values()) {
            qv2Var.a.d(qv2Var.b);
        }
    }

    @Override // kj0
    public final void g() {
        for (qv2 qv2Var : this.i.values()) {
            qv2Var.a.f(qv2Var.b);
        }
    }

    @Override // kj0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((qv2) it.next()).a.k();
        }
    }

    @Override // kj0
    public void q() {
        HashMap hashMap = this.i;
        for (qv2 qv2Var : hashMap.values()) {
            kj0 kj0Var = qv2Var.a;
            pv2 pv2Var = qv2Var.c;
            kj0Var.p(qv2Var.b);
            kj0Var.s(pv2Var);
            kj0Var.r(pv2Var);
        }
        hashMap.clear();
    }

    public abstract jc7 u(Integer num, jc7 jc7Var);

    public abstract void x(Integer num, kj0 kj0Var, nud nudVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [kc7, ov2] */
    public final void y(final Integer num, kj0 kj0Var) {
        HashMap hashMap = this.i;
        v2h.f(!hashMap.containsKey(num));
        ?? r1 = new kc7() { // from class: ov2
            @Override // kc7
            public final void a(kj0 kj0Var2, nud nudVar) {
                rv2.this.x(num, kj0Var2, nudVar);
            }
        };
        pv2 pv2Var = new pv2(this, num);
        hashMap.put(num, new qv2(kj0Var, r1, pv2Var));
        Handler handler = this.j;
        handler.getClass();
        kj0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) kj0Var.c.d;
        mc7 mc7Var = new mc7();
        mc7Var.a = handler;
        mc7Var.b = pv2Var;
        copyOnWriteArrayList.add(mc7Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = kj0Var.d.c;
        ay3 ay3Var = new ay3();
        ay3Var.a = handler2;
        ay3Var.b = pv2Var;
        copyOnWriteArrayList2.add(ay3Var);
        ew8 ew8Var = this.g;
        ew8Var.getClass();
        pf3 pf3Var = this.h;
        pf3Var.getClass();
        kj0Var.l(r1, ew8Var, pf3Var);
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
