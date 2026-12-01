// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class fs2 extends ch0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // ch0
    public final void e() {
        for (es2 es2Var : this.i.values()) {
            es2Var.a.d(es2Var.b);
        }
    }

    @Override // ch0
    public final void g() {
        for (es2 es2Var : this.i.values()) {
            es2Var.a.f(es2Var.b);
        }
    }

    @Override // ch0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((es2) it.next()).a.k();
        }
    }

    @Override // ch0
    public void q() {
        HashMap hashMap = this.i;
        for (es2 es2Var : hashMap.values()) {
            ch0 ch0Var = es2Var.a;
            ds2 ds2Var = es2Var.c;
            ch0Var.p(es2Var.b);
            ch0Var.s(ds2Var);
            ch0Var.r(ds2Var);
        }
        hashMap.clear();
    }

    public abstract y27 u(Integer num, y27 y27Var);

    public abstract void x(Integer num, ch0 ch0Var, exb exbVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [cs2, z27] */
    public final void y(final Integer num, ch0 ch0Var) {
        HashMap hashMap = this.i;
        y1f.f(!hashMap.containsKey(num));
        ?? r1 = new z27() { // from class: cs2
            @Override // z27
            public final void a(ch0 ch0Var2, exb exbVar) {
                fs2.this.x(num, ch0Var2, exbVar);
            }
        };
        ds2 ds2Var = new ds2(this, num);
        hashMap.put(num, new es2(ch0Var, r1, ds2Var));
        Handler handler = this.j;
        handler.getClass();
        ch0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ch0Var.c.d;
        b37 b37Var = new b37();
        b37Var.a = handler;
        b37Var.b = ds2Var;
        copyOnWriteArrayList.add(b37Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = ch0Var.d.c;
        ss3 ss3Var = new ss3();
        ss3Var.a = handler2;
        ss3Var.b = ds2Var;
        copyOnWriteArrayList2.add(ss3Var);
        yk8 yk8Var = this.g;
        yk8Var.getClass();
        rb3 rb3Var = this.h;
        rb3Var.getClass();
        ch0Var.l(r1, yk8Var, rb3Var);
        if (this.b.isEmpty()) {
            ch0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
