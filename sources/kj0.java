// default package

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class kj0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final jr c = new jr((Object) new CopyOnWriteArrayList(), 0, (Object) null, (byte) 10);
    public final by3 d = new by3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public nud f;
    public ew8 g;
    public pf3 h;

    public abstract boolean a(x57 x57Var);

    public final jr b(jc7 jc7Var) {
        return new jr(this.c.d, 0, (Object) jc7Var, (byte) 10);
    }

    public abstract o67 c(jc7 jc7Var, s63 s63Var, long j);

    public final void d(kc7 kc7Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(kc7Var);
        if (isEmpty || !hashSet.isEmpty()) {
            return;
        }
        e();
    }

    public final void f(kc7 kc7Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(kc7Var);
        if (isEmpty) {
            g();
        }
    }

    public nud h() {
        return null;
    }

    public abstract x57 i();

    public boolean j() {
        return true;
    }

    public final void l(kc7 kc7Var, ew8 ew8Var, pf3 pf3Var) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        v2h.f(looper == null || looper == myLooper);
        this.g = ew8Var;
        this.h = pf3Var;
        nud nudVar = this.f;
        this.a.add(kc7Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(kc7Var);
            pf3Var.getClass();
            m(pf3Var);
            return;
        }
        if (nudVar != null) {
            f(kc7Var);
            kc7Var.a(this, nudVar);
        }
    }

    public abstract void m(k5e k5eVar);

    public final void n(nud nudVar) {
        this.f = nudVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((kc7) obj).a(this, nudVar);
        }
    }

    public void o(o67 o67Var) {
        ws5 ws5Var = (ws5) o67Var;
        ws5Var.b.e.remove(ws5Var);
        for (vt5 vt5Var : ws5Var.N) {
            if (vt5Var.X) {
                for (ut5 ut5Var : vt5Var.P) {
                    ut5Var.l();
                    yx3 yx3Var = ut5Var.h;
                    if (yx3Var != null) {
                        yx3Var.c(ut5Var.e);
                        ut5Var.h = null;
                        ut5Var.g = null;
                    }
                }
            }
            ts5 ts5Var = vt5Var.d;
            int m = ts5Var.s.m();
            yg3 yg3Var = ts5Var.g;
            Uri b = ts5Var.e[m].b();
            xg3 xg3Var = (xg3) yg3Var.d.get(b);
            if (xg3Var != null) {
                HashMap hashMap = xg3Var.b;
                v2h.q(hashMap.containsKey(b));
                wg3 wg3Var = (wg3) hashMap.get(b);
                wg3Var.getClass();
                wg3Var.x = false;
            }
            ts5Var.o = null;
            vt5Var.s.i0(vt5Var);
            vt5Var.L.removeCallbacksAndMessages(null);
            vt5Var.b0 = true;
            vt5Var.M.clear();
        }
        ws5Var.K = null;
    }

    public final void p(kc7 kc7Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(kc7Var);
        if (!arrayList.isEmpty()) {
            d(kc7Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        q();
    }

    public abstract void q();

    public final void r(cy3 cy3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ay3 ay3Var = (ay3) it.next();
            if (ay3Var.b == cy3Var) {
                copyOnWriteArrayList.remove(ay3Var);
            }
        }
    }

    public final void s(nc7 nc7Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            mc7 mc7Var = (mc7) it.next();
            if (mc7Var.b == nc7Var) {
                copyOnWriteArrayList.remove(mc7Var);
            }
        }
    }

    public abstract void t(x57 x57Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
