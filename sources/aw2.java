// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class aw2 extends nj0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // nj0
    public final void e() {
        for (zv2 zv2Var : this.i.values()) {
            zv2Var.a.d(zv2Var.b);
        }
    }

    @Override // nj0
    public final void g() {
        for (zv2 zv2Var : this.i.values()) {
            zv2Var.a.f(zv2Var.b);
        }
    }

    @Override // nj0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((zv2) it.next()).a.k();
        }
    }

    @Override // nj0
    public void q() {
        HashMap hashMap = this.i;
        for (zv2 zv2Var : hashMap.values()) {
            nj0 nj0Var = zv2Var.a;
            yv2 yv2Var = zv2Var.c;
            nj0Var.p(zv2Var.b);
            nj0Var.s(yv2Var);
            nj0Var.r(yv2Var);
        }
        hashMap.clear();
    }

    public abstract fd7 u(Integer num, fd7 fd7Var);

    public abstract void x(Integer num, nj0 nj0Var, wcc wccVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [gd7, xv2] */
    public final void y(final Integer num, nj0 nj0Var) {
        HashMap hashMap = this.i;
        alf.f(!hashMap.containsKey(num));
        ?? r1 = new gd7() { // from class: xv2
            @Override // gd7
            public final void a(nj0 nj0Var2, wcc wccVar) {
                aw2.this.x(num, nj0Var2, wccVar);
            }
        };
        yv2 yv2Var = new yv2(this, num);
        hashMap.put(num, new zv2(nj0Var, r1, yv2Var));
        Handler handler = this.j;
        handler.getClass();
        nj0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) nj0Var.c.d;
        id7 id7Var = new id7();
        id7Var.a = handler;
        id7Var.b = yv2Var;
        copyOnWriteArrayList.add(id7Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = nj0Var.d.c;
        hy3 hy3Var = new hy3();
        hy3Var.a = handler2;
        hy3Var.b = yv2Var;
        copyOnWriteArrayList2.add(hy3Var);
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        yf3 yf3Var = this.h;
        yf3Var.getClass();
        nj0Var.l(r1, jx8Var, yf3Var);
        if (this.b.isEmpty()) {
            nj0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
