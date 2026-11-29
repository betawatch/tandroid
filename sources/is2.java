// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class is2 extends sh0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // sh0
    public final void e() {
        for (hs2 hs2Var : this.i.values()) {
            hs2Var.a.d(hs2Var.b);
        }
    }

    @Override // sh0
    public final void g() {
        for (hs2 hs2Var : this.i.values()) {
            hs2Var.a.f(hs2Var.b);
        }
    }

    @Override // sh0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((hs2) it.next()).a.k();
        }
    }

    @Override // sh0
    public void q() {
        HashMap hashMap = this.i;
        for (hs2 hs2Var : hashMap.values()) {
            sh0 sh0Var = hs2Var.a;
            gs2 gs2Var = hs2Var.c;
            sh0Var.p(hs2Var.b);
            sh0Var.s(gs2Var);
            sh0Var.r(gs2Var);
        }
        hashMap.clear();
    }

    public abstract s17 u(Integer num, s17 s17Var);

    public abstract void x(Integer num, sh0 sh0Var, cvb cvbVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [fs2, t17] */
    public final void y(final Integer num, sh0 sh0Var) {
        HashMap hashMap = this.i;
        kze.f(!hashMap.containsKey(num));
        ?? r1 = new t17() { // from class: fs2
            @Override // t17
            public final void a(sh0 sh0Var2, cvb cvbVar) {
                is2.this.x(num, sh0Var2, cvbVar);
            }
        };
        gs2 gs2Var = new gs2(this, num);
        hashMap.put(num, new hs2(sh0Var, r1, gs2Var));
        Handler handler = this.j;
        handler.getClass();
        sh0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) sh0Var.c.d;
        v17 v17Var = new v17();
        v17Var.a = handler;
        v17Var.b = gs2Var;
        copyOnWriteArrayList.add(v17Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = sh0Var.d.c;
        ts3 ts3Var = new ts3();
        ts3Var.a = handler2;
        ts3Var.b = gs2Var;
        copyOnWriteArrayList2.add(ts3Var);
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        tb3 tb3Var = this.h;
        tb3Var.getClass();
        sh0Var.l(r1, ti8Var, tb3Var);
        if (this.b.isEmpty()) {
            sh0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
