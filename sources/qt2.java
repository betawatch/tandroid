// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class qt2 extends bi0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // bi0
    public final void e() {
        for (pt2 pt2Var : this.i.values()) {
            pt2Var.a.d(pt2Var.b);
        }
    }

    @Override // bi0
    public final void g() {
        for (pt2 pt2Var : this.i.values()) {
            pt2Var.a.f(pt2Var.b);
        }
    }

    @Override // bi0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((pt2) it.next()).a.k();
        }
    }

    @Override // bi0
    public void q() {
        HashMap hashMap = this.i;
        for (pt2 pt2Var : hashMap.values()) {
            bi0 bi0Var = pt2Var.a;
            ot2 ot2Var = pt2Var.c;
            bi0Var.p(pt2Var.b);
            bi0Var.s(ot2Var);
            bi0Var.r(ot2Var);
        }
        hashMap.clear();
    }

    public abstract f77 u(Integer num, f77 f77Var);

    public abstract void x(Integer num, bi0 bi0Var, y4c y4cVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [g77, nt2] */
    public final void y(final Integer num, bi0 bi0Var) {
        HashMap hashMap = this.i;
        uaf.f(!hashMap.containsKey(num));
        ?? r1 = new g77() { // from class: nt2
            @Override // g77
            public final void a(bi0 bi0Var2, y4c y4cVar) {
                qt2.this.x(num, bi0Var2, y4cVar);
            }
        };
        ot2 ot2Var = new ot2(this, num);
        hashMap.put(num, new pt2(bi0Var, r1, ot2Var));
        Handler handler = this.j;
        handler.getClass();
        bi0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) bi0Var.c.d;
        i77 i77Var = new i77();
        i77Var.a = handler;
        i77Var.b = ot2Var;
        copyOnWriteArrayList.add(i77Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = bi0Var.d.c;
        mu3 mu3Var = new mu3();
        mu3Var.a = handler2;
        mu3Var.b = ot2Var;
        copyOnWriteArrayList2.add(mu3Var);
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        bd3 bd3Var = this.h;
        bd3Var.getClass();
        bi0Var.l(r1, vq8Var, bd3Var);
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
