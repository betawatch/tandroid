// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ut2 implements fha {
    public final fi9 a;
    public long b;

    public ut2(List list, List list2) {
        tu5 p = wu5.p();
        a7f.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new tt2((fha) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // fha
    public final boolean d() {
        int i = 0;
        while (true) {
            fi9 fi9Var = this.a;
            if (i >= fi9Var.d) {
                return false;
            }
            if (((tt2) fi9Var.get(i)).a.d()) {
                return true;
            }
            i++;
        }
    }

    @Override // fha
    public final long g() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            fi9 fi9Var = this.a;
            if (i >= fi9Var.d) {
                break;
            }
            long g = ((tt2) fi9Var.get(i)).a.g();
            if (g != Long.MIN_VALUE) {
                j = Math.min(j, g);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // fha
    public final boolean u(nh6 nh6Var) {
        boolean z;
        boolean z2 = false;
        do {
            long g = g();
            if (g == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                fi9 fi9Var = this.a;
                if (i >= fi9Var.d) {
                    break;
                }
                long g2 = ((tt2) fi9Var.get(i)).a.g();
                boolean z3 = g2 != Long.MIN_VALUE && g2 <= nh6Var.a;
                if (g2 == g || z3) {
                    z |= ((tt2) fi9Var.get(i)).a.u(nh6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // fha
    public final long v() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            fi9 fi9Var = this.a;
            if (i >= fi9Var.d) {
                break;
            }
            tt2 tt2Var = (tt2) fi9Var.get(i);
            long v = tt2Var.a.v();
            wu5 wu5Var = tt2Var.b;
            if ((wu5Var.contains(1) || wu5Var.contains(2) || wu5Var.contains(4)) && v != Long.MIN_VALUE) {
                j = Math.min(j, v);
            }
            if (v != Long.MIN_VALUE) {
                j2 = Math.min(j2, v);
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

    @Override // fha
    public final void w(long j) {
        int i = 0;
        while (true) {
            fi9 fi9Var = this.a;
            if (i >= fi9Var.d) {
                return;
            }
            ((tt2) fi9Var.get(i)).w(j);
            i++;
        }
    }
}
