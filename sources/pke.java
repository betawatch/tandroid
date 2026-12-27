// default package

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pke implements dje {
    public final eje a;
    public final Object b = new Object();
    public final tjd c;
    public final boolean d;
    public final long e;
    public int f;
    public int g;
    public final /* synthetic */ qke h;

    public pke(qke qkeVar, Context context, cje cjeVar, kq2 kq2Var, nch nchVar, List list, tjd tjdVar, long j, boolean z) {
        this.h = qkeVar;
        this.c = tjdVar;
        this.d = z;
        this.e = j;
        eje a = cjeVar.a(context, kq2Var, this, bv3.a, j, z);
        this.a = a;
        a.h(list);
        a.m(nchVar);
    }

    @Override // dje
    public final void a(long j) {
        this.h.h = j;
        try {
            this.h.f.b();
        } catch (pe4 e) {
            this.c.accept(e);
        }
    }

    public final void b() {
        boolean z;
        int i;
        synchronized (this.b) {
            int i2 = this.g;
            if (i2 <= 0 || (i = this.f) >= -1) {
                z = false;
            } else {
                z = true;
                this.f = i + 1;
                this.g = i2 - 1;
            }
        }
        if (z) {
            this.a.k(-3L);
        }
    }

    @Override // dje
    public final void c(lie lieVar) {
        this.c.accept(pe4.e(lieVar));
    }

    @Override // dje
    public final void i(int i, int i2) {
        ryb rybVar;
        try {
            rybVar = this.h.f.a(i, i2);
        } catch (pe4 e) {
            this.c.accept(e);
            rybVar = null;
        }
        this.a.p(rybVar);
    }

    @Override // dje
    public final void j(long j, boolean z) {
        if (this.d) {
            return;
        }
        synchronized (this.b) {
            this.g++;
        }
        b();
    }

    @Override // dje
    public final void l(float f) {
    }
}
