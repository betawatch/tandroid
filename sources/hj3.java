// default package

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hj3 implements o95 {
    public final gk3 a;
    public final kw7 b;
    public final ts4 c;
    public final s63 d;
    public final qie e;
    public boolean g;
    public kq2 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final fpd h = new fpd(1, false);
    public final l25 i = new l25(1);
    public final l25 j = new l25(1);
    public nch k = nch.e;

    public hj3(Context context, ts4 ts4Var, ScheduledExecutorService scheduledExecutorService, gk3 gk3Var, kw7 kw7Var) {
        this.a = gk3Var;
        this.b = kw7Var;
        this.c = ts4Var;
        this.d = new s63(context);
        qie qieVar = new qie(scheduledExecutorService, false, new nq2(gk3Var, (byte) 21));
        this.e = qieVar;
        qieVar.f(new dj3(this, (byte) 2), true);
    }

    @Override // o95
    public final void a(long j) {
        this.e.f(new cj3(this, j, (byte) 0), true);
    }

    public final synchronized up9 b() {
        if (this.h.d() == 0) {
            uv4 uv4Var = r06.b;
            return up9.e;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((gj3) this.f.valueAt(i)).a.isEmpty()) {
                uv4 uv4Var2 = r06.b;
                return up9.e;
            }
        }
        p06 p06Var = new p06(4);
        fj3 fj3Var = (fj3) ((gj3) this.f.get(this.o)).a.element();
        p06Var.c(fj3Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                gj3 gj3Var = (gj3) this.f.valueAt(i2);
                if (gj3Var.a.size() == 1 && !gj3Var.b) {
                    uv4 uv4Var3 = r06.b;
                    return up9.e;
                }
                Iterator it = gj3Var.a.iterator();
                long j = Long.MAX_VALUE;
                fj3 fj3Var2 = null;
                while (it.hasNext()) {
                    fj3 fj3Var3 = (fj3) it.next();
                    long j2 = fj3Var3.b.b;
                    long abs = Math.abs(j2 - fj3Var.b.b);
                    if (abs < j) {
                        fj3Var2 = fj3Var3;
                        j = abs;
                    }
                    if (j2 > fj3Var.b.b || (!it.hasNext() && gj3Var.b)) {
                        fj3Var2.getClass();
                        p06Var.c(fj3Var2);
                        break;
                    }
                }
            }
        }
        up9 g = p06Var.g();
        if (g.d == this.f.size()) {
            return g;
        }
        uv4 uv4Var4 = r06.b;
        return up9.e;
    }

    public final synchronized void c() {
        up9 b = b();
        if (b.isEmpty()) {
            return;
        }
        fj3 fj3Var = (fj3) b.get(this.o);
        l4g.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b.d) {
            n95 n95Var = ((fj3) b.get(i2)).b.a;
            x4b x4bVar = new x4b(n95Var.c, n95Var.d);
            int i4 = i3 + 1;
            int b2 = l06.b(objArr.length, i4);
            if (b2 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b2);
            }
            objArr[i3] = x4bVar;
            i2++;
            i3 = i4;
        }
        nch nchVar = this.k;
        up9 o = r06.o(i3, objArr);
        nchVar.getClass();
        x4b x4bVar2 = (x4b) o.get(0);
        this.h.c(this.c, x4bVar2.a, x4bVar2.b);
        n95 f = this.h.f();
        long j = fj3Var.b.b;
        this.i.b(j);
        l4g.b(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int i5 = 0;
        while (i < b.d) {
            e95 e95Var = new e95(((fj3) b.get(i)).b.a, ((fj3) b.get(i)).c);
            int i6 = i5 + 1;
            int b3 = l06.b(objArr2.length, i6);
            if (b3 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, b3);
            }
            objArr2[i5] = e95Var;
            i++;
            i5 = i6;
        }
        this.d.m(r06.o(i5, objArr2), f);
        this.j.b(qkf.j());
        nw7 nw7Var = this.b.a;
        v2h.q(!nw7Var.q);
        ie3.c();
        nw7Var.i.add(new iud(f, j));
        nw7Var.j.put(f.a, new lw7(this, j));
        nw7Var.b();
        gj3 gj3Var = (gj3) this.f.get(this.o);
        f(gj3Var, 1);
        d();
        if (this.g && gj3Var.a.isEmpty()) {
            this.a.B();
        }
    }

    public final synchronized void d() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                e((gj3) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void e(gj3 gj3Var) {
        int e;
        gj3 gj3Var2 = (gj3) this.f.get(this.o);
        if (gj3Var2.a.isEmpty() && gj3Var2.b) {
            f(gj3Var, gj3Var.a.size());
            return;
        }
        fj3 fj3Var = (fj3) gj3Var2.a.peek();
        final long j = fj3Var != null ? fj3Var.b.b : -9223372036854775807L;
        Iterable d76Var = new d76(gj3Var.a, new nz8() { // from class: ej3
            @Override // nz8
            public final boolean apply(Object obj) {
                return ((fj3) obj).b.b <= j;
            }
        });
        if (d76Var instanceof Collection) {
            e = ((Collection) d76Var).size();
        } else {
            Iterator it = d76Var.iterator();
            long j2 = 0;
            while (true) {
                e76 e76Var = (e76) it;
                if (!e76Var.hasNext()) {
                    break;
                }
                e76Var.next();
                j2++;
            }
            e = lwg.e(j2);
        }
        f(gj3Var, Math.max(e - 1, 0));
    }

    public final synchronized void f(gj3 gj3Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            fj3 fj3Var = (fj3) gj3Var.a.remove();
            fj3Var.a.a(fj3Var.b.b);
        }
    }
}
