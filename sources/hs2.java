// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hs2 implements fda {
    public final ce9 a;
    public long b;

    public hs2(List list, List list2) {
        mr5 p = pr5.p();
        x1f.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new gs2((fda) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // fda
    public final long e() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            ce9 ce9Var = this.a;
            if (i >= ce9Var.d) {
                break;
            }
            long e = ((gs2) ce9Var.get(i)).a.e();
            if (e != Long.MIN_VALUE) {
                j = Math.min(j, e);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // fda
    public final boolean f() {
        int i = 0;
        while (true) {
            ce9 ce9Var = this.a;
            if (i >= ce9Var.d) {
                return false;
            }
            if (((gs2) ce9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override // fda
    public final boolean r(de6 de6Var) {
        boolean z;
        boolean z2 = false;
        do {
            long e = e();
            if (e == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                ce9 ce9Var = this.a;
                if (i >= ce9Var.d) {
                    break;
                }
                long e2 = ((gs2) ce9Var.get(i)).a.e();
                boolean z3 = e2 != Long.MIN_VALUE && e2 <= de6Var.a;
                if (e2 == e || z3) {
                    z |= ((gs2) ce9Var.get(i)).a.r(de6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // fda
    public final long s() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            ce9 ce9Var = this.a;
            if (i >= ce9Var.d) {
                break;
            }
            gs2 gs2Var = (gs2) ce9Var.get(i);
            long s = gs2Var.a.s();
            pr5 pr5Var = gs2Var.b;
            if ((pr5Var.contains(1) || pr5Var.contains(2) || pr5Var.contains(4)) && s != Long.MIN_VALUE) {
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

    @Override // fda
    public final void t(long j) {
        int i = 0;
        while (true) {
            ce9 ce9Var = this.a;
            if (i >= ce9Var.d) {
                return;
            }
            ((gs2) ce9Var.get(i)).t(j);
            i++;
        }
    }
}
