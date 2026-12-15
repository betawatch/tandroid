// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class st2 extends bi0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // bi0
    public final void e() {
        for (rt2 rt2Var : this.i.values()) {
            rt2Var.a.d(rt2Var.b);
        }
    }

    @Override // bi0
    public final void g() {
        for (rt2 rt2Var : this.i.values()) {
            rt2Var.a.f(rt2Var.b);
        }
    }

    @Override // bi0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((rt2) it.next()).a.k();
        }
    }

    @Override // bi0
    public void q() {
        HashMap hashMap = this.i;
        for (rt2 rt2Var : hashMap.values()) {
            bi0 bi0Var = rt2Var.a;
            qt2 qt2Var = rt2Var.c;
            bi0Var.p(rt2Var.b);
            bi0Var.s(qt2Var);
            bi0Var.r(qt2Var);
        }
        hashMap.clear();
    }

    public abstract a67 u(Integer num, a67 a67Var);

    public abstract void x(Integer num, bi0 bi0Var, j2c j2cVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [b67, pt2] */
    public final void y(final Integer num, bi0 bi0Var) {
        HashMap hashMap = this.i;
        m7f.f(!hashMap.containsKey(num));
        ?? r1 = new b67() { // from class: pt2
            @Override // b67
            public final void a(bi0 bi0Var2, j2c j2cVar) {
                st2.this.x(num, bi0Var2, j2cVar);
            }
        };
        qt2 qt2Var = new qt2(this, num);
        hashMap.put(num, new rt2(bi0Var, r1, qt2Var));
        Handler handler = this.j;
        handler.getClass();
        bi0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) bi0Var.c.d;
        d67 d67Var = new d67();
        d67Var.a = handler;
        d67Var.b = qt2Var;
        copyOnWriteArrayList.add(d67Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = bi0Var.d.c;
        lu3 lu3Var = new lu3();
        lu3Var.a = handler2;
        lu3Var.b = qt2Var;
        copyOnWriteArrayList2.add(lu3Var);
        dp8 dp8Var = this.g;
        dp8Var.getClass();
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        bi0Var.l(r1, dp8Var, gd3Var);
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
