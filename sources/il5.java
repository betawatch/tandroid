// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class il5 extends nl5 {
    public final byte d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final kt3 q;
    public final rs5 r;
    public final rs5 s;
    public final vs5 t;
    public final long u;
    public final hl5 v;
    public final rs5 w;
    public final fl5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public il5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, kt3 kt3Var, List list2, List list3, hl5 hl5Var, Map map, List list4, fl5 fl5Var) {
        super(str, list, z3);
        long j6;
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = kt3Var;
        this.r = rs5.q(list2);
        this.s = rs5.q(list3);
        this.t = vs5.b(map);
        this.w = rs5.q(list4);
        this.x = fl5Var;
        if (!list3.isEmpty()) {
            dl5 dl5Var = (dl5) oye.b(list3);
            j6 = dl5Var.e + dl5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            fl5 fl5Var2 = (fl5) oye.b(list2);
            j6 = fl5Var2.e + fl5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = hl5Var;
    }

    @Override // lj4
    public final Object a(List list) {
        return this;
    }
}
