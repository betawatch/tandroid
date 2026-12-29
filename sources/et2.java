// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class et2 extends ri0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // ri0
    public final void e() {
        for (dt2 dt2Var : this.i.values()) {
            dt2Var.a.d(dt2Var.b);
        }
    }

    @Override // ri0
    public final void g() {
        for (dt2 dt2Var : this.i.values()) {
            dt2Var.a.f(dt2Var.b);
        }
    }

    @Override // ri0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((dt2) it.next()).a.k();
        }
    }

    @Override // ri0
    public void q() {
        HashMap hashMap = this.i;
        for (dt2 dt2Var : hashMap.values()) {
            ri0 ri0Var = dt2Var.a;
            ct2 ct2Var = dt2Var.c;
            ri0Var.p(dt2Var.b);
            ri0Var.s(ct2Var);
            ri0Var.r(ct2Var);
        }
        hashMap.clear();
    }

    public abstract h77 u(Integer num, h77 h77Var);

    public abstract void x(Integer num, ri0 ri0Var, dqe dqeVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [bt2, i77] */
    public final void y(final Integer num, ri0 ri0Var) {
        HashMap hashMap = this.i;
        wyh.f(!hashMap.containsKey(num));
        ?? r1 = new i77() { // from class: bt2
            @Override // i77
            public final void a(ri0 ri0Var2, dqe dqeVar) {
                et2.this.x(num, ri0Var2, dqeVar);
            }
        };
        ct2 ct2Var = new ct2(this, num);
        hashMap.put(num, new dt2(ri0Var, r1, ct2Var));
        Handler handler = this.j;
        handler.getClass();
        ri0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ri0Var.c.d;
        k77 k77Var = new k77();
        k77Var.a = handler;
        k77Var.b = ct2Var;
        copyOnWriteArrayList.add(k77Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = ri0Var.d.c;
        bv3 bv3Var = new bv3();
        bv3Var.a = handler2;
        bv3Var.b = ct2Var;
        copyOnWriteArrayList2.add(bv3Var);
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        uc3 uc3Var = this.h;
        uc3Var.getClass();
        ri0Var.l(r1, mq8Var, uc3Var);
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
