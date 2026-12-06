// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ct2 extends uh0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // uh0
    public final void e() {
        for (bt2 bt2Var : this.i.values()) {
            bt2Var.a.d(bt2Var.b);
        }
    }

    @Override // uh0
    public final void g() {
        for (bt2 bt2Var : this.i.values()) {
            bt2Var.a.f(bt2Var.b);
        }
    }

    @Override // uh0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((bt2) it.next()).a.k();
        }
    }

    @Override // uh0
    public void q() {
        HashMap hashMap = this.i;
        for (bt2 bt2Var : hashMap.values()) {
            uh0 uh0Var = bt2Var.a;
            at2 at2Var = bt2Var.c;
            uh0Var.p(bt2Var.b);
            uh0Var.s(at2Var);
            uh0Var.r(at2Var);
        }
        hashMap.clear();
    }

    public abstract j47 u(Integer num, j47 j47Var);

    public abstract void x(Integer num, uh0 uh0Var, uzb uzbVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [k47, zs2] */
    public final void y(final Integer num, uh0 uh0Var) {
        HashMap hashMap = this.i;
        u4f.f(!hashMap.containsKey(num));
        ?? r1 = new k47() { // from class: zs2
            @Override // k47
            public final void a(uh0 uh0Var2, uzb uzbVar) {
                ct2.this.x(num, uh0Var2, uzbVar);
            }
        };
        at2 at2Var = new at2(this, num);
        hashMap.put(num, new bt2(uh0Var, r1, at2Var));
        Handler handler = this.j;
        handler.getClass();
        uh0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) uh0Var.c.d;
        m47 m47Var = new m47();
        m47Var.a = handler;
        m47Var.b = at2Var;
        copyOnWriteArrayList.add(m47Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = uh0Var.d.c;
        st3 st3Var = new st3();
        st3Var.a = handler2;
        st3Var.b = at2Var;
        copyOnWriteArrayList2.add(st3Var);
        cn8 cn8Var = this.g;
        cn8Var.getClass();
        pc3 pc3Var = this.h;
        pc3Var.getClass();
        uh0Var.l(r1, cn8Var, pc3Var);
        if (this.b.isEmpty()) {
            uh0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
