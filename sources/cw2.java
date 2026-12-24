// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cw2 implements zqa {
    public final zq9 a;
    public long b;

    public cw2(List list, List list2) {
        z06 p = b16.p();
        alf.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new bw2((zqa) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override // zqa
    public final boolean f() {
        int i = 0;
        while (true) {
            zq9 zq9Var = this.a;
            if (i >= zq9Var.d) {
                return false;
            }
            if (((bw2) zq9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override // zqa
    public final long h() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            zq9 zq9Var = this.a;
            if (i >= zq9Var.d) {
                break;
            }
            long h = ((bw2) zq9Var.get(i)).a.h();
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

    @Override // zqa
    public final boolean t(fo6 fo6Var) {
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
                zq9 zq9Var = this.a;
                if (i >= zq9Var.d) {
                    break;
                }
                long h2 = ((bw2) zq9Var.get(i)).a.h();
                boolean z3 = h2 != Long.MIN_VALUE && h2 <= fo6Var.a;
                if (h2 == h || z3) {
                    z |= ((bw2) zq9Var.get(i)).a.t(fo6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // zqa
    public final long v() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            zq9 zq9Var = this.a;
            if (i >= zq9Var.d) {
                break;
            }
            bw2 bw2Var = (bw2) zq9Var.get(i);
            long v = bw2Var.a.v();
            b16 b16Var = bw2Var.b;
            if ((b16Var.contains(1) || b16Var.contains(2) || b16Var.contains(4)) && v != Long.MIN_VALUE) {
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

    @Override // zqa
    public final void w(long j) {
        int i = 0;
        while (true) {
            zq9 zq9Var = this.a;
            if (i >= zq9Var.d) {
                return;
            }
            ((bw2) zq9Var.get(i)).w(j);
            i++;
        }
    }
}
