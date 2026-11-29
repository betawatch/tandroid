// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ks2 implements bba {
    public final bc9 a;
    public long b;

    public ks2(List list, List list2) {
        hq5 p = kq5.p();
        kze.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new js2((bba) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // bba
    public final boolean e() {
        int i = 0;
        while (true) {
            bc9 bc9Var = this.a;
            if (i >= bc9Var.d) {
                return false;
            }
            if (((js2) bc9Var.get(i)).a.e()) {
                return true;
            }
            i++;
        }
    }

    @Override // bba
    public final long f() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            bc9 bc9Var = this.a;
            if (i >= bc9Var.d) {
                break;
            }
            long f = ((js2) bc9Var.get(i)).a.f();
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

    @Override // bba
    public final boolean s(wc6 wc6Var) {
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
                bc9 bc9Var = this.a;
                if (i >= bc9Var.d) {
                    break;
                }
                long f2 = ((js2) bc9Var.get(i)).a.f();
                boolean z3 = f2 != Long.MIN_VALUE && f2 <= wc6Var.a;
                if (f2 == f || z3) {
                    z |= ((js2) bc9Var.get(i)).a.s(wc6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // bba
    public final long t() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            bc9 bc9Var = this.a;
            if (i >= bc9Var.d) {
                break;
            }
            js2 js2Var = (js2) bc9Var.get(i);
            long t = js2Var.a.t();
            kq5 kq5Var = js2Var.b;
            if ((kq5Var.contains(1) || kq5Var.contains(2) || kq5Var.contains(4)) && t != Long.MIN_VALUE) {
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

    @Override // bba
    public final void u(long j) {
        int i = 0;
        while (true) {
            bc9 bc9Var = this.a;
            if (i >= bc9Var.d) {
                return;
            }
            ((js2) bc9Var.get(i)).u(j);
            i++;
        }
    }
}
