// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nr2 implements vaa {
    public final rb9 a;
    public long b;

    public nr2(List list, List list2) {
        lp5 p = op5.p();
        yye.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new mr2((vaa) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // vaa
    public final boolean e() {
        int i = 0;
        while (true) {
            rb9 rb9Var = this.a;
            if (i >= rb9Var.d) {
                return false;
            }
            if (((mr2) rb9Var.get(i)).a.e()) {
                return true;
            }
            i++;
        }
    }

    @Override // vaa
    public final long h() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            rb9 rb9Var = this.a;
            if (i >= rb9Var.d) {
                break;
            }
            long h = ((mr2) rb9Var.get(i)).a.h();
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

    @Override // vaa
    public final boolean s(bc6 bc6Var) {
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
                rb9 rb9Var = this.a;
                if (i >= rb9Var.d) {
                    break;
                }
                long h2 = ((mr2) rb9Var.get(i)).a.h();
                boolean z3 = h2 != Long.MIN_VALUE && h2 <= bc6Var.a;
                if (h2 == h || z3) {
                    z |= ((mr2) rb9Var.get(i)).a.s(bc6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // vaa
    public final long t() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            rb9 rb9Var = this.a;
            if (i >= rb9Var.d) {
                break;
            }
            mr2 mr2Var = (mr2) rb9Var.get(i);
            long t = mr2Var.a.t();
            op5 op5Var = mr2Var.b;
            if ((op5Var.contains(1) || op5Var.contains(2) || op5Var.contains(4)) && t != Long.MIN_VALUE) {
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

    @Override // vaa
    public final void u(long j) {
        int i = 0;
        while (true) {
            rb9 rb9Var = this.a;
            if (i >= rb9Var.d) {
                return;
            }
            ((mr2) rb9Var.get(i)).u(j);
            i++;
        }
    }
}
