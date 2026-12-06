// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class t84 implements pmc, fn8 {
    public pmc a;
    public t84 b;

    public final void a() {
        t84 t84Var = this.b;
        if (t84Var != null) {
            t84Var.a();
        }
    }

    @Override // pmc
    public final void b(long j, long j2, or4 or4Var, MediaFormat mediaFormat) {
        pmc pmcVar = this.a;
        if (pmcVar != null) {
            pmcVar.b(j, j2, or4Var, mediaFormat);
        }
    }

    public final void c() {
        t84 t84Var = this.b;
        if (t84Var != null) {
            t84Var.c();
        }
    }

    @Override // fn8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (pmc) obj;
            return;
        }
        if (i == 8) {
            this.b = (t84) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            lec.d();
        }
    }
}
