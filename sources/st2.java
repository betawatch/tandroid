// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class st2 implements hja {
    public final gk9 a;
    public long b;

    public st2(List list, List list2) {
        iv5 p = lv5.p();
        uaf.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new rt2((hja) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // hja
    public final boolean g() {
        int i = 0;
        while (true) {
            gk9 gk9Var = this.a;
            if (i >= gk9Var.d) {
                return false;
            }
            if (((rt2) gk9Var.get(i)).a.g()) {
                return true;
            }
            i++;
        }
    }

    @Override // hja
    public final long h() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            gk9 gk9Var = this.a;
            if (i >= gk9Var.d) {
                break;
            }
            long h = ((rt2) gk9Var.get(i)).a.h();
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

    @Override // hja
    public final boolean t(ei6 ei6Var) {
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
                gk9 gk9Var = this.a;
                if (i >= gk9Var.d) {
                    break;
                }
                long h2 = ((rt2) gk9Var.get(i)).a.h();
                boolean z3 = h2 != Long.MIN_VALUE && h2 <= ei6Var.a;
                if (h2 == h || z3) {
                    z |= ((rt2) gk9Var.get(i)).a.t(ei6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // hja
    public final long v() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            gk9 gk9Var = this.a;
            if (i >= gk9Var.d) {
                break;
            }
            rt2 rt2Var = (rt2) gk9Var.get(i);
            long v = rt2Var.a.v();
            lv5 lv5Var = rt2Var.b;
            if ((lv5Var.contains(1) || lv5Var.contains(2) || lv5Var.contains(4)) && v != Long.MIN_VALUE) {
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

    @Override // hja
    public final void w(long j) {
        int i = 0;
        while (true) {
            gk9 gk9Var = this.a;
            if (i >= gk9Var.d) {
                return;
            }
            ((rt2) gk9Var.get(i)).w(j);
            i++;
        }
    }
}
