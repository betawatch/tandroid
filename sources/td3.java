// default package

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class td3 implements y05 {
    public final mq6 a;
    public final fk7 b;
    public final nf3 c;
    public final qg2 d;
    public final pmf e;
    public boolean g;
    public nl2 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final eue h = new eue(1, false);
    public final du4 i = new du4(1);
    public final du4 j = new du4(1);
    public kfi k = kfi.d;

    public td3(Context context, nf3 nf3Var, ScheduledExecutorService scheduledExecutorService, mq6 mq6Var, fk7 fk7Var) {
        this.a = mq6Var;
        this.b = fk7Var;
        this.c = nf3Var;
        this.d = new qg2(context);
        pmf pmfVar = new pmf(scheduledExecutorService, false, new ql2(mq6Var, (byte) 21));
        this.e = pmfVar;
        pmfVar.f(new pd3(this, (byte) 2), true);
    }

    @Override // y05
    public final void a(long j) {
        this.e.f(new od3(this, j, (byte) 0), true);
    }

    public final synchronized da9 b() {
        if (this.h.d() == 0) {
            sn4 sn4Var = xp5.b;
            return da9.e;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((sd3) this.f.valueAt(i)).a.isEmpty()) {
                sn4 sn4Var2 = xp5.b;
                return da9.e;
            }
        }
        vp5 vp5Var = new vp5(4);
        rd3 rd3Var = (rd3) ((sd3) this.f.get(this.o)).a.element();
        vp5Var.c(rd3Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                sd3 sd3Var = (sd3) this.f.valueAt(i2);
                if (sd3Var.a.size() == 1 && !sd3Var.b) {
                    sn4 sn4Var3 = xp5.b;
                    return da9.e;
                }
                Iterator it = sd3Var.a.iterator();
                long j = Long.MAX_VALUE;
                rd3 rd3Var2 = null;
                while (it.hasNext()) {
                    rd3 rd3Var3 = (rd3) it.next();
                    long j2 = rd3Var3.b.b;
                    long abs = Math.abs(j2 - rd3Var.b.b);
                    if (abs < j) {
                        rd3Var2 = rd3Var3;
                        j = abs;
                    }
                    if (j2 > rd3Var.b.b || (!it.hasNext() && sd3Var.b)) {
                        rd3Var2.getClass();
                        vp5Var.c(rd3Var2);
                        break;
                    }
                }
            }
        }
        da9 g = vp5Var.g();
        if (g.d == this.f.size()) {
            return g;
        }
        sn4 sn4Var4 = xp5.b;
        return da9.e;
    }

    public final synchronized void c() {
        da9 b = b();
        if (b.isEmpty()) {
            return;
        }
        rd3 rd3Var = (rd3) b.get(this.o);
        inh.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b.d) {
            x05 x05Var = ((rd3) b.get(i2)).b.a;
            bla blaVar = new bla(x05Var.c, x05Var.d);
            int i4 = i3 + 1;
            int b2 = sp5.b(objArr.length, i4);
            if (b2 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b2);
            }
            objArr[i3] = blaVar;
            i2++;
            i3 = i4;
        }
        kfi kfiVar = this.k;
        da9 o = xp5.o(i3, objArr);
        kfiVar.getClass();
        bla blaVar2 = (bla) o.get(0);
        this.h.c(this.c, blaVar2.a, blaVar2.b);
        x05 f = this.h.f();
        long j = rd3Var.b.b;
        this.i.b(j);
        inh.b(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int i5 = 0;
        while (i < b.d) {
            o05 o05Var = new o05(((rd3) b.get(i)).b.a, ((rd3) b.get(i)).c);
            int i6 = i5 + 1;
            int b3 = sp5.b(objArr2.length, i6);
            if (b3 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, b3);
            }
            objArr2[i5] = o05Var;
            i++;
            i5 = i6;
        }
        this.d.m(xp5.o(i5, objArr2), f);
        this.j.b(kng.j());
        ik7 ik7Var = this.b.a;
        d7i.q(!ik7Var.q);
        t83.c();
        ik7Var.i.add(new yye(f, j));
        ik7Var.j.put(f.a, new gk7(this, j));
        ik7Var.b();
        sd3 sd3Var = (sd3) this.f.get(this.o);
        f(sd3Var, 1);
        d();
        if (this.g && sd3Var.a.isEmpty()) {
            this.a.X();
        }
    }

    public final synchronized void d() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                e((sd3) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void e(sd3 sd3Var) {
        int e;
        sd3 sd3Var2 = (sd3) this.f.get(this.o);
        if (sd3Var2.a.isEmpty() && sd3Var2.b) {
            f(sd3Var, sd3Var.a.size());
            return;
        }
        rd3 rd3Var = (rd3) sd3Var2.a.peek();
        final long j = rd3Var != null ? rd3Var.b.b : -9223372036854775807L;
        Iterable aw5Var = new aw5(sd3Var.a, new xl8() { // from class: qd3
            @Override // xl8
            public final boolean apply(Object obj) {
                return ((rd3) obj).b.b <= j;
            }
        });
        if (aw5Var instanceof Collection) {
            e = ((Collection) aw5Var).size();
        } else {
            Iterator it = aw5Var.iterator();
            long j2 = 0;
            while (true) {
                bw5 bw5Var = (bw5) it;
                if (!bw5Var.hasNext()) {
                    break;
                }
                bw5Var.next();
                j2++;
            }
            e = k1i.e(j2);
        }
        f(sd3Var, Math.max(e - 1, 0));
    }

    public final synchronized void f(sd3 sd3Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            rd3 rd3Var = (rd3) sd3Var.a.remove();
            rd3Var.a.a(rd3Var.b.b);
        }
    }
}
