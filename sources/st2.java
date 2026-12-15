// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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

    public abstract w57 u(Integer num, w57 w57Var);

    public abstract void x(Integer num, bi0 bi0Var, a2c a2cVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [pt2, x57] */
    public final void y(final Integer num, bi0 bi0Var) {
        HashMap hashMap = this.i;
        a7f.f(!hashMap.containsKey(num));
        ?? r1 = new x57() { // from class: pt2
            @Override // x57
            public final void a(bi0 bi0Var2, a2c a2cVar) {
                st2.this.x(num, bi0Var2, a2cVar);
            }
        };
        qt2 qt2Var = new qt2(this, num);
        hashMap.put(num, new rt2(bi0Var, r1, qt2Var));
        Handler handler = this.j;
        handler.getClass();
        bi0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) bi0Var.c.d;
        z57 z57Var = new z57();
        z57Var.a = handler;
        z57Var.b = qt2Var;
        copyOnWriteArrayList.add(z57Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = bi0Var.d.c;
        iu3 iu3Var = new iu3();
        iu3Var.a = handler2;
        iu3Var.b = qt2Var;
        copyOnWriteArrayList2.add(iu3Var);
        zo8 zo8Var = this.g;
        zo8Var.getClass();
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        bi0Var.l(r1, zo8Var, gd3Var);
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
