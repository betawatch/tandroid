// default package

import android.net.Uri;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ewa extends dqe {
    public static final Object r = new Object();
    public final long e;
    public final long f;
    public final long g = -9223372036854775807L;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final yji o;
    public final u07 p;
    public final o07 q;

    static {
        h07 h07Var = new h07();
        h07Var.b = "SinglePeriodTimeline";
        h07Var.e = Uri.EMPTY;
        h07Var.a();
    }

    public ewa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, yji yjiVar, u07 u07Var, o07 o07Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = yjiVar;
        u07Var.getClass();
        this.p = u07Var;
        this.q = o07Var;
    }

    @Override // dqe
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // dqe
    public final aqe f(int i, aqe aqeVar, boolean z) {
        wyh.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        fa faVar = fa.c;
        aqeVar.h(null, obj, 0, this.h, j, false);
        return aqeVar;
    }

    @Override // dqe
    public final int h() {
        return 1;
    }

    @Override // dqe
    public final Object l(int i) {
        wyh.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // dqe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cqe m(int i, cqe cqeVar, long j) {
        long j2;
        wyh.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            cqeVar.b(cqe.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return cqeVar;
        }
        j2 = j3;
        cqeVar.b(cqe.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return cqeVar;
    }

    @Override // dqe
    public final int o() {
        return 1;
    }
}
