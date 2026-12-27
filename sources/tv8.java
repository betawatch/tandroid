// default package

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tv8 implements dje {
    public static final oc B = new oc(2);
    public int A;
    public final Context a;
    public final mw7 b;
    public final SparseArray c;
    public final boolean d;
    public final uj3 e;
    public final ov8 f;
    public final rzb g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final wie j;
    public hs k = new hs();
    public bx4 l;
    public final nch m;
    public final up9 n;
    public tzb o;
    public eje p;
    public kie q;
    public long r;
    public int s;
    public Pair t;
    public int u;
    public byte v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public tv8(ct3 ct3Var) {
        this.a = (Context) ct3Var.d;
        mw7 mw7Var = (mw7) ct3Var.f;
        mw7Var.getClass();
        this.b = mw7Var;
        this.c = new SparseArray();
        uv4 uv4Var = r06.b;
        this.n = up9.e;
        this.m = nch.e;
        this.d = ct3Var.a;
        rzb rzbVar = (rzb) ct3Var.g;
        this.g = rzbVar;
        long j = ct3Var.c;
        this.i = j != -9223372036854775807L ? -j : -9223372036854775807L;
        wie wieVar = (wie) ct3Var.h;
        this.j = wieVar;
        this.e = new uj3((vie) ct3Var.e, wieVar, rzbVar);
        this.f = new ov8(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new bx4(new ax4());
        this.r = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.z = -1;
        this.v = (byte) 0;
    }

    @Override // dje
    public final void a(long j) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((qv8) it.next()).getClass();
        }
    }

    public final void b(boolean z) {
        hs hsVar;
        if (this.v == 1) {
            this.u++;
            this.e.o(z);
            while (true) {
                int u = this.k.u();
                hsVar = this.k;
                if (u <= 1) {
                    break;
                } else {
                    hsVar.m();
                }
            }
            if (hsVar.u() == 1) {
                sv8 sv8Var = (sv8) this.k.m();
                sv8Var.getClass();
                this.r = sv8Var.a;
                this.s = sv8Var.b;
                e();
            }
            this.w = -9223372036854775807L;
            if (z) {
                this.x = -9223372036854775807L;
                this.y = false;
            }
            tzb tzbVar = this.o;
            tzbVar.getClass();
            tzbVar.f(new vo8(this, (byte) 18));
        }
    }

    @Override // dje
    public final void c(lie lieVar) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            qv8 qv8Var = (qv8) it.next();
            qv8Var.i.execute(new h98((Object) qv8Var, (Object) qv8Var.h, (Object) lieVar, (byte) 18));
        }
    }

    public final void d(Surface surface, int i, int i2) {
        eje ejeVar = this.p;
        if (ejeVar == null) {
            return;
        }
        uj3 uj3Var = this.e;
        if (surface != null) {
            ejeVar.p(new ryb(surface, i, i2, 0, false));
            uj3Var.f(surface, new x4b(i, i2));
        } else {
            ejeVar.p(null);
            uj3Var.m();
        }
    }

    public final void e() {
        bx4 bx4Var = this.l;
        long j = this.r;
        int i = this.s;
        uv4 uv4Var = r06.b;
        this.e.v(i, j, bx4Var, up9.e);
    }

    @Override // dje
    public final void i(int i, int i2) {
        ax4 a = this.l.a();
        a.z = i;
        a.A = i2;
        this.l = new bx4(a);
        e();
    }

    @Override // dje
    public final void j(long j, boolean z) {
        if (this.u <= 0) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                qv8 qv8Var = (qv8) it.next();
                qv8Var.i.execute(new pv8(qv8Var.h, (byte) 0));
            }
            if (z) {
                kie kieVar = this.q;
                if (kieVar != null) {
                    kieVar.a(j, -9223372036854775807L, this.l, null);
                    return;
                }
                return;
            }
            this.w = j;
            sv8 sv8Var = (sv8) this.k.n(j);
            if (sv8Var != null) {
                this.r = sv8Var.a;
                this.s = sv8Var.b;
                e();
            }
            ov8 ov8Var = this.f;
            uj3 uj3Var = this.e;
            uj3Var.g(j, ov8Var);
            long j2 = this.x;
            if (j2 == -9223372036854775807L || j < j2) {
                return;
            }
            uj3Var.b();
            this.y = true;
        }
    }

    @Override // dje
    public final void l(float f) {
        ax4 a = this.l.a();
        a.a(f);
        this.l = new bx4(a);
        e();
    }
}
