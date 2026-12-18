// default package

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lv8 implements czc {
    public static final tc B = new tc(2);
    public int A;
    public final Context a;
    public final tv7 b;
    public final SparseArray c;
    public final boolean d;
    public final zi3 e;
    public final gv8 f;
    public final dzb g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final vyc j;
    public jr k = new jr();
    public ew4 l;
    public final jsf m;
    public final hp9 n;
    public fzb o;
    public dzc p;
    public jyc q;
    public long r;
    public int s;
    public Pair t;
    public int u;
    public byte v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public lv8(ds3 ds3Var) {
        this.a = (Context) ds3Var.d;
        tv7 tv7Var = (tv7) ds3Var.f;
        tv7Var.getClass();
        this.b = tv7Var;
        this.c = new SparseArray();
        xu4 xu4Var = uz5.b;
        this.n = hp9.e;
        this.m = jsf.e;
        this.d = ds3Var.a;
        dzb dzbVar = (dzb) ds3Var.g;
        this.g = dzbVar;
        long j = ds3Var.c;
        this.i = j != -9223372036854775807L ? -j : -9223372036854775807L;
        vyc vycVar = (vyc) ds3Var.h;
        this.j = vycVar;
        this.e = new zi3((uyc) ds3Var.e, vycVar, dzbVar);
        this.f = new gv8(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new ew4(new dw4());
        this.r = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.z = -1;
        this.v = (byte) 0;
    }

    @Override // czc
    public final void a(long j) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((iv8) it.next()).getClass();
        }
    }

    public final void b(boolean z) {
        jr jrVar;
        if (this.v == 1) {
            this.u++;
            this.e.n(z);
            while (true) {
                int u = this.k.u();
                jrVar = this.k;
                if (u <= 1) {
                    break;
                } else {
                    jrVar.m();
                }
            }
            if (jrVar.u() == 1) {
                kv8 kv8Var = (kv8) this.k.m();
                kv8Var.getClass();
                this.r = kv8Var.a;
                this.s = kv8Var.b;
                e();
            }
            this.w = -9223372036854775807L;
            if (z) {
                this.x = -9223372036854775807L;
                this.y = false;
            }
            fzb fzbVar = this.o;
            fzbVar.getClass();
            fzbVar.f(new pr8(this, (byte) 12));
        }
    }

    @Override // czc
    public final void c(kyc kycVar) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            iv8 iv8Var = (iv8) it.next();
            iv8Var.i.execute(new yf8((Object) iv8Var, (Object) iv8Var.h, (Object) kycVar, (byte) 14));
        }
    }

    public final void d(Surface surface, int i, int i2) {
        dzc dzcVar = this.p;
        if (dzcVar == null) {
            return;
        }
        zi3 zi3Var = this.e;
        if (surface != null) {
            dzcVar.p(new dyb(surface, i, i2, 0, false));
            zi3Var.f(surface, new h4b(i, i2));
        } else {
            dzcVar.p(null);
            zi3Var.l();
        }
    }

    public final void e() {
        ew4 ew4Var = this.l;
        long j = this.r;
        int i = this.s;
        xu4 xu4Var = uz5.b;
        this.e.v(i, j, ew4Var, hp9.e);
    }

    @Override // czc
    public final void g(int i, int i2) {
        dw4 a = this.l.a();
        a.z = i;
        a.A = i2;
        this.l = new ew4(a);
        e();
    }

    @Override // czc
    public final void i(long j, boolean z) {
        if (this.u <= 0) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                iv8 iv8Var = (iv8) it.next();
                iv8Var.i.execute(new hv8(iv8Var.h, (byte) 0));
            }
            if (z) {
                jyc jycVar = this.q;
                if (jycVar != null) {
                    jycVar.a(j, -9223372036854775807L, this.l, null);
                    return;
                }
                return;
            }
            this.w = j;
            kv8 kv8Var = (kv8) this.k.n(j);
            if (kv8Var != null) {
                this.r = kv8Var.a;
                this.s = kv8Var.b;
                e();
            }
            gv8 gv8Var = this.f;
            zi3 zi3Var = this.e;
            zi3Var.g(j, gv8Var);
            long j2 = this.x;
            if (j2 == -9223372036854775807L || j < j2) {
                return;
            }
            zi3Var.b();
            this.y = true;
        }
    }

    @Override // czc
    public final void k(float f) {
        dw4 a = this.l.a();
        a.a(f);
        this.l = new ew4(a);
        e();
    }
}
