// default package

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ki0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final yq c = new yq((Object) new CopyOnWriteArrayList(), 0, (Object) null, (byte) 10);
    public final cs3 d = new cs3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public dze f;
    public yi8 g;
    public aa3 h;

    public abstract boolean a(pu6 pu6Var);

    public final yq b(c17 c17Var) {
        return new yq(this.c.d, 0, (Object) c17Var, (byte) 10);
    }

    public abstract hv6 c(c17 c17Var, qg2 qg2Var, long j);

    public final void d(d17 d17Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(d17Var);
        if (isEmpty || !hashSet.isEmpty()) {
            return;
        }
        e();
    }

    public final void f(d17 d17Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(d17Var);
        if (isEmpty) {
            g();
        }
    }

    public dze h() {
        return null;
    }

    public abstract pu6 i();

    public boolean j() {
        return true;
    }

    public final void l(d17 d17Var, yi8 yi8Var, aa3 aa3Var) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        d7i.f(looper == null || looper == myLooper);
        this.g = yi8Var;
        this.h = aa3Var;
        dze dzeVar = this.f;
        this.a.add(d17Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(d17Var);
            aa3Var.getClass();
            m(aa3Var);
            return;
        }
        if (dzeVar != null) {
            f(d17Var);
            d17Var.a(this, dzeVar);
        }
    }

    public abstract void m(m9f m9fVar);

    public final void n(dze dzeVar) {
        this.f = dzeVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((d17) obj).a(this, dzeVar);
        }
    }

    public void o(hv6 hv6Var) {
        ji5 ji5Var = (ji5) hv6Var;
        ji5Var.b.e.remove(ji5Var);
        for (ij5 ij5Var : ji5Var.N) {
            if (ij5Var.X) {
                for (hj5 hj5Var : ij5Var.P) {
                    hj5Var.l();
                    zr3 zr3Var = hj5Var.h;
                    if (zr3Var != null) {
                        zr3Var.c(hj5Var.e);
                        hj5Var.h = null;
                        hj5Var.g = null;
                    }
                }
            }
            gi5 gi5Var = ij5Var.d;
            int m = gi5Var.s.m();
            kb3 kb3Var = gi5Var.g;
            Uri b = gi5Var.e[m].b();
            jb3 jb3Var = (jb3) kb3Var.d.get(b);
            if (jb3Var != null) {
                HashMap hashMap = jb3Var.b;
                d7i.q(hashMap.containsKey(b));
                ib3 ib3Var = (ib3) hashMap.get(b);
                ib3Var.getClass();
                ib3Var.x = false;
            }
            gi5Var.o = null;
            ij5Var.s.h0(ij5Var);
            ij5Var.L.removeCallbacksAndMessages(null);
            ij5Var.b0 = true;
            ij5Var.M.clear();
        }
        ji5Var.K = null;
    }

    public final void p(d17 d17Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(d17Var);
        if (!arrayList.isEmpty()) {
            d(d17Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        q();
    }

    public abstract void q();

    public final void r(ds3 ds3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            bs3 bs3Var = (bs3) it.next();
            if (bs3Var.b == ds3Var) {
                copyOnWriteArrayList.remove(bs3Var);
            }
        }
    }

    public final void s(g17 g17Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            f17 f17Var = (f17) it.next();
            if (f17Var.b == g17Var) {
                copyOnWriteArrayList.remove(f17Var);
            }
        }
    }

    public abstract void t(pu6 pu6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
