// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class sq2 extends ki0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // ki0
    public final void e() {
        for (rq2 rq2Var : this.i.values()) {
            rq2Var.a.d(rq2Var.b);
        }
    }

    @Override // ki0
    public final void g() {
        for (rq2 rq2Var : this.i.values()) {
            rq2Var.a.f(rq2Var.b);
        }
    }

    @Override // ki0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((rq2) it.next()).a.k();
        }
    }

    @Override // ki0
    public void q() {
        HashMap hashMap = this.i;
        for (rq2 rq2Var : hashMap.values()) {
            ki0 ki0Var = rq2Var.a;
            qq2 qq2Var = rq2Var.c;
            ki0Var.p(rq2Var.b);
            ki0Var.s(qq2Var);
            ki0Var.r(qq2Var);
        }
        hashMap.clear();
    }

    public abstract c17 u(Integer num, c17 c17Var);

    public abstract void x(Integer num, ki0 ki0Var, dze dzeVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [d17, pq2] */
    public final void y(final Integer num, ki0 ki0Var) {
        HashMap hashMap = this.i;
        d7i.f(!hashMap.containsKey(num));
        ?? r1 = new d17() { // from class: pq2
            @Override // d17
            public final void a(ki0 ki0Var2, dze dzeVar) {
                sq2.this.x(num, ki0Var2, dzeVar);
            }
        };
        qq2 qq2Var = new qq2(this, num);
        hashMap.put(num, new rq2(ki0Var, r1, qq2Var));
        Handler handler = this.j;
        handler.getClass();
        ki0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ki0Var.c.d;
        f17 f17Var = new f17();
        f17Var.a = handler;
        f17Var.b = qq2Var;
        copyOnWriteArrayList.add(f17Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = ki0Var.d.c;
        bs3 bs3Var = new bs3();
        bs3Var.a = handler2;
        bs3Var.b = qq2Var;
        copyOnWriteArrayList2.add(bs3Var);
        yi8 yi8Var = this.g;
        yi8Var.getClass();
        aa3 aa3Var = this.h;
        aa3Var.getClass();
        ki0Var.l(r1, yi8Var, aa3Var);
        if (this.b.isEmpty()) {
            ki0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
