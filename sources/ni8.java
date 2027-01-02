// default package

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ni8 implements cnf {
    public static final mc B = new mc(2);
    public int A;
    public final Context a;
    public final hk7 b;
    public final SparseArray c;
    public final boolean d;
    public final ge3 e;
    public final ii8 f;
    public final peb g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final vmf j;
    public wr k = new wr();
    public wo4 l;
    public final kfi m;
    public final da9 n;
    public reb o;
    public dnf p;
    public jmf q;
    public long r;
    public int s;
    public Pair t;
    public int u;
    public byte v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public ni8(dn3 dn3Var) {
        this.a = (Context) dn3Var.d;
        hk7 hk7Var = (hk7) dn3Var.f;
        hk7Var.getClass();
        this.b = hk7Var;
        this.c = new SparseArray();
        sn4 sn4Var = xp5.b;
        this.n = da9.e;
        this.m = kfi.d;
        this.d = dn3Var.a;
        peb pebVar = (peb) dn3Var.g;
        this.g = pebVar;
        long j = dn3Var.c;
        this.i = j != -9223372036854775807L ? -j : -9223372036854775807L;
        vmf vmfVar = (vmf) dn3Var.h;
        this.j = vmfVar;
        this.e = new ge3((umf) dn3Var.e, vmfVar, pebVar);
        this.f = new ii8(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new wo4(new vo4());
        this.r = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.z = -1;
        this.v = (byte) 0;
    }

    @Override // cnf
    public final void a(long j) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((ki8) it.next()).getClass();
        }
    }

    public final void b(boolean z) {
        wr wrVar;
        if (this.v == 1) {
            this.u++;
            this.e.o(z);
            while (true) {
                int v = this.k.v();
                wrVar = this.k;
                if (v <= 1) {
                    break;
                } else {
                    wrVar.n();
                }
            }
            if (wrVar.v() == 1) {
                mi8 mi8Var = (mi8) this.k.n();
                mi8Var.getClass();
                this.r = mi8Var.a;
                this.s = mi8Var.b;
                e();
            }
            this.w = -9223372036854775807L;
            if (z) {
                this.x = -9223372036854775807L;
                this.y = false;
            }
            reb rebVar = this.o;
            rebVar.getClass();
            rebVar.f(new rb8(this, (byte) 18));
        }
    }

    public final void c(Surface surface, int i, int i2) {
        dnf dnfVar = this.p;
        if (dnfVar == null) {
            return;
        }
        ge3 ge3Var = this.e;
        if (surface != null) {
            dnfVar.q(new pdb(surface, i, i2, 0, false));
            ge3Var.f(surface, new bla(i, i2));
        } else {
            dnfVar.q(null);
            ge3Var.m();
        }
    }

    @Override // cnf
    public final void d(kmf kmfVar) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ki8 ki8Var = (ki8) it.next();
            ki8Var.i.execute(new uv7((Object) ki8Var, (Object) ki8Var.h, (Object) kmfVar, (byte) 21));
        }
    }

    public final void e() {
        wo4 wo4Var = this.l;
        long j = this.r;
        int i = this.s;
        sn4 sn4Var = xp5.b;
        this.e.v(i, j, wo4Var, da9.e);
    }

    @Override // cnf
    public final void h(int i, int i2) {
        vo4 a = this.l.a();
        a.z = i;
        a.A = i2;
        this.l = new wo4(a);
        e();
    }

    @Override // cnf
    public final void i(long j, boolean z) {
        if (this.u <= 0) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                ki8 ki8Var = (ki8) it.next();
                ki8Var.i.execute(new ji8(ki8Var.h, (byte) 0));
            }
            if (z) {
                jmf jmfVar = this.q;
                if (jmfVar != null) {
                    jmfVar.b(j, -9223372036854775807L, this.l, null);
                    return;
                }
                return;
            }
            this.w = j;
            mi8 mi8Var = (mi8) this.k.o(j);
            if (mi8Var != null) {
                this.r = mi8Var.a;
                this.s = mi8Var.b;
                e();
            }
            ii8 ii8Var = this.f;
            ge3 ge3Var = this.e;
            ge3Var.g(j, ii8Var);
            long j2 = this.x;
            if (j2 == -9223372036854775807L || j < j2) {
                return;
            }
            ge3Var.b();
            this.y = true;
        }
    }

    @Override // cnf
    public final void m(float f) {
        vo4 a = this.l.a();
        a.a(f);
        this.l = new wo4(a);
        e();
    }
}
