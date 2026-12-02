// default package

import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hs2 implements gda {
    public final de9 a;
    public long b;

    public hs2(List list, List list2) {
        lr5 p = or5.p();
        y1f.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new gs2((gda) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // gda
    public final long e() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            de9 de9Var = this.a;
            if (i >= de9Var.d) {
                break;
            }
            long e = ((gs2) de9Var.get(i)).a.e();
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

    @Override // gda
    public final boolean f() {
        int i = 0;
        while (true) {
            de9 de9Var = this.a;
            if (i >= de9Var.d) {
                return false;
            }
            if (((gs2) de9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override // gda
    public final boolean r(ce6 ce6Var) {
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
                de9 de9Var = this.a;
                if (i >= de9Var.d) {
                    break;
                }
                long e2 = ((gs2) de9Var.get(i)).a.e();
                boolean z3 = e2 != Long.MIN_VALUE && e2 <= ce6Var.a;
                if (e2 == e || z3) {
                    z |= ((gs2) de9Var.get(i)).a.r(ce6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // gda
    public final long s() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            de9 de9Var = this.a;
            if (i >= de9Var.d) {
                break;
            }
            gs2 gs2Var = (gs2) de9Var.get(i);
            long s = gs2Var.a.s();
            or5 or5Var = gs2Var.b;
            if ((or5Var.contains(1) || or5Var.contains(2) || or5Var.contains(4)) && s != Long.MIN_VALUE) {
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

    @Override // gda
    public final void t(long j) {
        int i = 0;
        while (true) {
            de9 de9Var = this.a;
            if (i >= de9Var.d) {
                return;
            }
            ((gs2) de9Var.get(i)).t(j);
            i++;
        }
    }
}
