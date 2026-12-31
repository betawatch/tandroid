// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class or2 extends li0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // li0
    public final void e() {
        for (nr2 nr2Var : this.i.values()) {
            nr2Var.a.d(nr2Var.b);
        }
    }

    @Override // li0
    public final void g() {
        for (nr2 nr2Var : this.i.values()) {
            nr2Var.a.f(nr2Var.b);
        }
    }

    @Override // li0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((nr2) it.next()).a.k();
        }
    }

    @Override // li0
    public void q() {
        HashMap hashMap = this.i;
        for (nr2 nr2Var : hashMap.values()) {
            li0 li0Var = nr2Var.a;
            mr2 mr2Var = nr2Var.c;
            li0Var.p(nr2Var.b);
            li0Var.s(mr2Var);
            li0Var.r(mr2Var);
        }
        hashMap.clear();
    }

    public abstract k37 u(Integer num, k37 k37Var);

    public abstract void x(Integer num, li0 li0Var, zye zyeVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [l37, lr2] */
    public final void y(final Integer num, li0 li0Var) {
        HashMap hashMap = this.i;
        a7i.f(!hashMap.containsKey(num));
        ?? r1 = new l37() { // from class: lr2
            @Override // l37
            public final void a(li0 li0Var2, zye zyeVar) {
                or2.this.x(num, li0Var2, zyeVar);
            }
        };
        mr2 mr2Var = new mr2(this, num);
        hashMap.put(num, new nr2(li0Var, r1, mr2Var));
        Handler handler = this.j;
        handler.getClass();
        li0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) li0Var.c.d;
        n37 n37Var = new n37();
        n37Var.a = handler;
        n37Var.b = mr2Var;
        copyOnWriteArrayList.add(n37Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = li0Var.d.c;
        lt3 lt3Var = new lt3();
        lt3Var.a = handler2;
        lt3Var.b = mr2Var;
        copyOnWriteArrayList2.add(lt3Var);
        sl8 sl8Var = this.g;
        sl8Var.getClass();
        fb3 fb3Var = this.h;
        fb3Var.getClass();
        li0Var.l(r1, sl8Var, fb3Var);
        if (this.b.isEmpty()) {
            li0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
