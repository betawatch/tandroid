// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class dt2 extends ri0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // ri0
    public final void e() {
        for (ct2 ct2Var : this.i.values()) {
            ct2Var.a.d(ct2Var.b);
        }
    }

    @Override // ri0
    public final void g() {
        for (ct2 ct2Var : this.i.values()) {
            ct2Var.a.f(ct2Var.b);
        }
    }

    @Override // ri0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((ct2) it.next()).a.k();
        }
    }

    @Override // ri0
    public void q() {
        HashMap hashMap = this.i;
        for (ct2 ct2Var : hashMap.values()) {
            ri0 ri0Var = ct2Var.a;
            bt2 bt2Var = ct2Var.c;
            ri0Var.p(ct2Var.b);
            ri0Var.s(bt2Var);
            ri0Var.r(bt2Var);
        }
        hashMap.clear();
    }

    public abstract a67 u(Integer num, a67 a67Var);

    public abstract void x(Integer num, ri0 ri0Var, cne cneVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [at2, b67] */
    public final void y(final Integer num, ri0 ri0Var) {
        HashMap hashMap = this.i;
        evh.f(!hashMap.containsKey(num));
        ?? r1 = new b67() { // from class: at2
            @Override // b67
            public final void a(ri0 ri0Var2, cne cneVar) {
                dt2.this.x(num, ri0Var2, cneVar);
            }
        };
        bt2 bt2Var = new bt2(this, num);
        hashMap.put(num, new ct2(ri0Var, r1, bt2Var));
        Handler handler = this.j;
        handler.getClass();
        ri0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ri0Var.c.d;
        d67 d67Var = new d67();
        d67Var.a = handler;
        d67Var.b = bt2Var;
        copyOnWriteArrayList.add(d67Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = ri0Var.d.c;
        av3 av3Var = new av3();
        av3Var.a = handler2;
        av3Var.b = bt2Var;
        copyOnWriteArrayList2.add(av3Var);
        uo8 uo8Var = this.g;
        uo8Var.getClass();
        tc3 tc3Var = this.h;
        tc3Var.getClass();
        ri0Var.l(r1, uo8Var, tc3Var);
        if (this.b.isEmpty()) {
            ri0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
