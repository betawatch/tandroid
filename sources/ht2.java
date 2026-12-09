// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ht2 extends ai0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // ai0
    public final void e() {
        for (gt2 gt2Var : this.i.values()) {
            gt2Var.a.d(gt2Var.b);
        }
    }

    @Override // ai0
    public final void g() {
        for (gt2 gt2Var : this.i.values()) {
            gt2Var.a.f(gt2Var.b);
        }
    }

    @Override // ai0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((gt2) it.next()).a.k();
        }
    }

    @Override // ai0
    public void q() {
        HashMap hashMap = this.i;
        for (gt2 gt2Var : hashMap.values()) {
            ai0 ai0Var = gt2Var.a;
            ft2 ft2Var = gt2Var.c;
            ai0Var.p(gt2Var.b);
            ai0Var.s(ft2Var);
            ai0Var.r(ft2Var);
        }
        hashMap.clear();
    }

    public abstract n57 u(Integer num, n57 n57Var);

    public abstract void x(Integer num, ai0 ai0Var, o0c o0cVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [et2, o57] */
    public final void y(final Integer num, ai0 ai0Var) {
        HashMap hashMap = this.i;
        p5f.f(!hashMap.containsKey(num));
        ?? r1 = new o57() { // from class: et2
            @Override // o57
            public final void a(ai0 ai0Var2, o0c o0cVar) {
                ht2.this.x(num, ai0Var2, o0cVar);
            }
        };
        ft2 ft2Var = new ft2(this, num);
        hashMap.put(num, new gt2(ai0Var, r1, ft2Var));
        Handler handler = this.j;
        handler.getClass();
        ai0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ai0Var.c.d;
        q57 q57Var = new q57();
        q57Var.a = handler;
        q57Var.b = ft2Var;
        copyOnWriteArrayList.add(q57Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = ai0Var.d.c;
        wt3 wt3Var = new wt3();
        wt3Var.a = handler2;
        wt3Var.b = ft2Var;
        copyOnWriteArrayList2.add(wt3Var);
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        uc3 uc3Var = this.h;
        uc3Var.getClass();
        ai0Var.l(r1, jo8Var, uc3Var);
        if (this.b.isEmpty()) {
            ai0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
