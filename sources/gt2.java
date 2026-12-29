// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gt2 implements iia {
    public final gj9 a;
    public long b;

    public gt2(List list, List list2) {
        dv5 p = fv5.p();
        wyh.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new ft2((iia) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override // iia
    public final boolean f() {
        int i = 0;
        while (true) {
            gj9 gj9Var = this.a;
            if (i >= gj9Var.d) {
                return false;
            }
            if (((ft2) gj9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override // iia
    public final long j() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            gj9 gj9Var = this.a;
            if (i >= gj9Var.d) {
                break;
            }
            long j2 = ((ft2) gj9Var.get(i)).a.j();
            if (j2 != Long.MIN_VALUE) {
                j = Math.min(j, j2);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // iia
    public final boolean t(wh6 wh6Var) {
        boolean z;
        boolean z2 = false;
        do {
            long j = j();
            if (j == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                gj9 gj9Var = this.a;
                if (i >= gj9Var.d) {
                    break;
                }
                long j2 = ((ft2) gj9Var.get(i)).a.j();
                boolean z3 = j2 != Long.MIN_VALUE && j2 <= wh6Var.a;
                if (j2 == j || z3) {
                    z |= ((ft2) gj9Var.get(i)).a.t(wh6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // iia
    public final long u() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            gj9 gj9Var = this.a;
            if (i >= gj9Var.d) {
                break;
            }
            ft2 ft2Var = (ft2) gj9Var.get(i);
            long u = ft2Var.a.u();
            fv5 fv5Var = ft2Var.b;
            if ((fv5Var.contains(1) || fv5Var.contains(2) || fv5Var.contains(4)) && u != Long.MIN_VALUE) {
                j = Math.min(j, u);
            }
            if (u != Long.MIN_VALUE) {
                j2 = Math.min(j2, u);
            }
            i++;
        }
        if (j != Long.MAX_VALUE) {
            this.b = j;
            return j;
        }
        if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j3 = this.b;
        return j3 != -9223372036854775807L ? j3 : j2;
    }

    @Override // iia
    public final void v(long j) {
        int i = 0;
        while (true) {
            gj9 gj9Var = this.a;
            if (i >= gj9Var.d) {
                return;
            }
            ((ft2) gj9Var.get(i)).v(j);
            i++;
        }
    }
}
