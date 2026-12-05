// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class at2 implements cfa {
    public final yf9 a;
    public long b;

    public at2(List list, List list2) {
        os5 p = rs5.p();
        q4f.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new zs2((cfa) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // cfa
    public final long e() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            yf9 yf9Var = this.a;
            if (i >= yf9Var.d) {
                break;
            }
            long e = ((zs2) yf9Var.get(i)).a.e();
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

    @Override // cfa
    public final boolean f() {
        int i = 0;
        while (true) {
            yf9 yf9Var = this.a;
            if (i >= yf9Var.d) {
                return false;
            }
            if (((zs2) yf9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override // cfa
    public final boolean r(if6 if6Var) {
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
                yf9 yf9Var = this.a;
                if (i >= yf9Var.d) {
                    break;
                }
                long e2 = ((zs2) yf9Var.get(i)).a.e();
                boolean z3 = e2 != Long.MIN_VALUE && e2 <= if6Var.a;
                if (e2 == e || z3) {
                    z |= ((zs2) yf9Var.get(i)).a.r(if6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // cfa
    public final long s() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            yf9 yf9Var = this.a;
            if (i >= yf9Var.d) {
                break;
            }
            zs2 zs2Var = (zs2) yf9Var.get(i);
            long s = zs2Var.a.s();
            rs5 rs5Var = zs2Var.b;
            if ((rs5Var.contains(1) || rs5Var.contains(2) || rs5Var.contains(4)) && s != Long.MIN_VALUE) {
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

    @Override // cfa
    public final void t(long j) {
        int i = 0;
        while (true) {
            yf9 yf9Var = this.a;
            if (i >= yf9Var.d) {
                return;
            }
            ((zs2) yf9Var.get(i)).t(j);
            i++;
        }
    }
}
