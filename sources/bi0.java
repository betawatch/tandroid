// default package

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class bi0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final kq c = new kq((Object) new CopyOnWriteArrayList(), 0, (Object) null, (byte) 10);
    public final nu3 d = new nu3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public y4c f;
    public vq8 g;
    public bd3 h;

    public abstract boolean a(p07 p07Var);

    public final kq b(f77 f77Var) {
        return new kq(this.c.d, 0, (Object) f77Var, (byte) 10);
    }

    public abstract h17 c(f77 f77Var, ue3 ue3Var, long j);

    public final void d(g77 g77Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(g77Var);
        if (isEmpty || !hashSet.isEmpty()) {
            return;
        }
        e();
    }

    public final void f(g77 g77Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(g77Var);
        if (isEmpty) {
            g();
        }
    }

    public y4c h() {
        return null;
    }

    public abstract p07 i();

    public boolean j() {
        return true;
    }

    public final void l(g77 g77Var, vq8 vq8Var, bd3 bd3Var) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        vaf.f(looper == null || looper == myLooper);
        this.g = vq8Var;
        this.h = bd3Var;
        y4c y4cVar = this.f;
        this.a.add(g77Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(g77Var);
            bd3Var.getClass();
            m(bd3Var);
            return;
        }
        if (y4cVar != null) {
            f(g77Var);
            g77Var.a(this, y4cVar);
        }
    }

    public abstract void m(ufc ufcVar);

    public final void n(y4c y4cVar) {
        this.f = y4cVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g77) obj).a(this, y4cVar);
        }
    }

    public void o(h17 h17Var) {
        tn5 tn5Var = (tn5) h17Var;
        tn5Var.b.e.remove(tn5Var);
        for (so5 so5Var : tn5Var.K) {
            if (so5Var.U) {
                for (ro5 ro5Var : so5Var.M) {
                    ro5Var.l();
                    ku3 ku3Var = ro5Var.h;
                    if (ku3Var != null) {
                        ku3Var.c(ro5Var.e);
                        ro5Var.h = null;
                        ro5Var.g = null;
                    }
                }
            }
            qn5 qn5Var = so5Var.d;
            int m = qn5Var.s.m();
            de3 de3Var = qn5Var.g;
            Uri b = qn5Var.e[m].b();
            ce3 ce3Var = (ce3) de3Var.d.get(b);
            if (ce3Var != null) {
                HashMap hashMap = ce3Var.b;
                vaf.p(hashMap.containsKey(b));
                be3 be3Var = (be3) hashMap.get(b);
                be3Var.getClass();
                be3Var.x = false;
            }
            qn5Var.o = null;
            so5Var.s.g0(so5Var);
            so5Var.I.removeCallbacksAndMessages(null);
            so5Var.Y = true;
            so5Var.J.clear();
        }
        tn5Var.H = null;
    }

    public final void p(g77 g77Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(g77Var);
        if (!arrayList.isEmpty()) {
            d(g77Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        q();
    }

    public abstract void q();

    public final void r(ou3 ou3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            mu3 mu3Var = (mu3) it.next();
            if (mu3Var.b == ou3Var) {
                copyOnWriteArrayList.remove(mu3Var);
            }
        }
    }

    public final void s(j77 j77Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            i77 i77Var = (i77) it.next();
            if (i77Var.b == j77Var) {
                copyOnWriteArrayList.remove(i77Var);
            }
        }
    }

    public abstract void t(p07 p07Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
