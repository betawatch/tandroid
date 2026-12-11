// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class gt2 extends bi0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // bi0
    public final void e() {
        for (ft2 ft2Var : this.i.values()) {
            ft2Var.a.d(ft2Var.b);
        }
    }

    @Override // bi0
    public final void g() {
        for (ft2 ft2Var : this.i.values()) {
            ft2Var.a.f(ft2Var.b);
        }
    }

    @Override // bi0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((ft2) it.next()).a.k();
        }
    }

    @Override // bi0
    public void q() {
        HashMap hashMap = this.i;
        for (ft2 ft2Var : hashMap.values()) {
            bi0 bi0Var = ft2Var.a;
            et2 et2Var = ft2Var.c;
            bi0Var.p(ft2Var.b);
            bi0Var.s(et2Var);
            bi0Var.r(et2Var);
        }
        hashMap.clear();
    }

    public abstract b57 u(Integer num, b57 b57Var);

    public abstract void x(Integer num, bi0 bi0Var, j0c j0cVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [c57, dt2] */
    public final void y(final Integer num, bi0 bi0Var) {
        HashMap hashMap = this.i;
        g5f.f(!hashMap.containsKey(num));
        ?? r1 = new c57() { // from class: dt2
            @Override // c57
            public final void a(bi0 bi0Var2, j0c j0cVar) {
                gt2.this.x(num, bi0Var2, j0cVar);
            }
        };
        et2 et2Var = new et2(this, num);
        hashMap.put(num, new ft2(bi0Var, r1, et2Var));
        Handler handler = this.j;
        handler.getClass();
        bi0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) bi0Var.c.d;
        e57 e57Var = new e57();
        e57Var.a = handler;
        e57Var.b = et2Var;
        copyOnWriteArrayList.add(e57Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = bi0Var.d.c;
        ut3 ut3Var = new ut3();
        ut3Var.a = handler2;
        ut3Var.b = et2Var;
        copyOnWriteArrayList2.add(ut3Var);
        zn8 zn8Var = this.g;
        zn8Var.getClass();
        sc3 sc3Var = this.h;
        sc3Var.getClass();
        bi0Var.l(r1, zn8Var, sc3Var);
        if (this.b.isEmpty()) {
            bi0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
