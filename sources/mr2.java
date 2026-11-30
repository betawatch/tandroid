// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class mr2 extends rg0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // rg0
    public final void e() {
        for (lr2 lr2Var : this.i.values()) {
            lr2Var.a.d(lr2Var.b);
        }
    }

    @Override // rg0
    public final void g() {
        for (lr2 lr2Var : this.i.values()) {
            lr2Var.a.f(lr2Var.b);
        }
    }

    @Override // rg0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((lr2) it.next()).a.k();
        }
    }

    @Override // rg0
    public void q() {
        HashMap hashMap = this.i;
        for (lr2 lr2Var : hashMap.values()) {
            rg0 rg0Var = lr2Var.a;
            kr2 kr2Var = lr2Var.c;
            rg0Var.p(lr2Var.b);
            rg0Var.s(kr2Var);
            rg0Var.r(kr2Var);
        }
        hashMap.clear();
    }

    public abstract a27 u(Integer num, a27 a27Var);

    public abstract void x(Integer num, rg0 rg0Var, xvb xvbVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [b27, jr2] */
    public final void y(final Integer num, rg0 rg0Var) {
        HashMap hashMap = this.i;
        u0f.f(!hashMap.containsKey(num));
        ?? r1 = new b27() { // from class: jr2
            @Override // b27
            public final void a(rg0 rg0Var2, xvb xvbVar) {
                mr2.this.x(num, rg0Var2, xvbVar);
            }
        };
        kr2 kr2Var = new kr2(this, num);
        hashMap.put(num, new lr2(rg0Var, r1, kr2Var));
        Handler handler = this.j;
        handler.getClass();
        rg0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) rg0Var.c.d;
        d27 d27Var = new d27();
        d27Var.a = handler;
        d27Var.b = kr2Var;
        copyOnWriteArrayList.add(d27Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = rg0Var.d.c;
        yr3 yr3Var = new yr3();
        yr3Var.a = handler2;
        yr3Var.b = kr2Var;
        copyOnWriteArrayList2.add(yr3Var);
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        xa3 xa3Var = this.h;
        xa3Var.getClass();
        rg0Var.l(r1, sj8Var, xa3Var);
        if (this.b.isEmpty()) {
            rg0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
