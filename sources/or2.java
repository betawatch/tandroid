// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class or2 implements bca {
    public final yc9 a;
    public long b;

    public or2(List list, List list2) {
        pq5 p = sq5.p();
        u0f.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new nr2((bca) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // bca
    public final boolean e() {
        int i = 0;
        while (true) {
            yc9 yc9Var = this.a;
            if (i >= yc9Var.d) {
                return false;
            }
            if (((nr2) yc9Var.get(i)).a.e()) {
                return true;
            }
            i++;
        }
    }

    @Override // bca
    public final long f() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            yc9 yc9Var = this.a;
            if (i >= yc9Var.d) {
                break;
            }
            long f = ((nr2) yc9Var.get(i)).a.f();
            if (f != Long.MIN_VALUE) {
                j = Math.min(j, f);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // bca
    public final boolean r(fd6 fd6Var) {
        boolean z;
        boolean z2 = false;
        do {
            long f = f();
            if (f == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                yc9 yc9Var = this.a;
                if (i >= yc9Var.d) {
                    break;
                }
                long f2 = ((nr2) yc9Var.get(i)).a.f();
                boolean z3 = f2 != Long.MIN_VALUE && f2 <= fd6Var.a;
                if (f2 == f || z3) {
                    z |= ((nr2) yc9Var.get(i)).a.r(fd6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // bca
    public final long s() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            yc9 yc9Var = this.a;
            if (i >= yc9Var.d) {
                break;
            }
            nr2 nr2Var = (nr2) yc9Var.get(i);
            long s = nr2Var.a.s();
            sq5 sq5Var = nr2Var.b;
            if ((sq5Var.contains(1) || sq5Var.contains(2) || sq5Var.contains(4)) && s != Long.MIN_VALUE) {
                j = Math.min(j, s);
            }
            if (s != Long.MIN_VALUE) {
                j2 = Math.min(j2, s);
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

    @Override // bca
    public final void t(long j) {
        int i = 0;
        while (true) {
            yc9 yc9Var = this.a;
            if (i >= yc9Var.d) {
                return;
            }
            ((nr2) yc9Var.get(i)).t(j);
            i++;
        }
    }
}
