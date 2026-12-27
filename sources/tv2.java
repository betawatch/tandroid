// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tv2 implements spa {
    public final up9 a;
    public long b;

    public tv2(List list, List list2) {
        p06 p = r06.p();
        v2h.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new sv2((spa) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override // spa
    public final boolean f() {
        int i = 0;
        while (true) {
            up9 up9Var = this.a;
            if (i >= up9Var.d) {
                return false;
            }
            if (((sv2) up9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override // spa
    public final long h() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            up9 up9Var = this.a;
            if (i >= up9Var.d) {
                break;
            }
            long h = ((sv2) up9Var.get(i)).a.h();
            if (h != Long.MIN_VALUE) {
                j = Math.min(j, h);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // spa
    public final boolean s(wn6 wn6Var) {
        boolean z;
        boolean z2 = false;
        do {
            long h = h();
            if (h == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                up9 up9Var = this.a;
                if (i >= up9Var.d) {
                    break;
                }
                long h2 = ((sv2) up9Var.get(i)).a.h();
                boolean z3 = h2 != Long.MIN_VALUE && h2 <= wn6Var.a;
                if (h2 == h || z3) {
                    z |= ((sv2) up9Var.get(i)).a.s(wn6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // spa
    public final long t() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            up9 up9Var = this.a;
            if (i >= up9Var.d) {
                break;
            }
            sv2 sv2Var = (sv2) up9Var.get(i);
            long t = sv2Var.a.t();
            r06 r06Var = sv2Var.b;
            if ((r06Var.contains(1) || r06Var.contains(2) || r06Var.contains(4)) && t != Long.MIN_VALUE) {
                j = Math.min(j, t);
            }
            if (t != Long.MIN_VALUE) {
                j2 = Math.min(j2, t);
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

    @Override // spa
    public final void v(long j) {
        int i = 0;
        while (true) {
            up9 up9Var = this.a;
            if (i >= up9Var.d) {
                return;
            }
            ((sv2) up9Var.get(i)).v(j);
            i++;
        }
    }
}
