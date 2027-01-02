// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ja0 extends iz2 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final ka0 g;
    public final jb0 h;
    public final ib0 i;
    public final na0 j;
    public final List k;
    public final int l;

    public ja0(String str, String str2, String str3, long j, Long l, boolean z, ka0 ka0Var, jb0 jb0Var, ib0 ib0Var, na0 na0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = ka0Var;
        this.h = jb0Var;
        this.i = ib0Var;
        this.j = na0Var;
        this.k = list;
        this.l = i;
    }

    public final ia0 a() {
        ia0 ia0Var = new ia0();
        ia0Var.a = this.a;
        ia0Var.b = this.b;
        ia0Var.c = this.c;
        ia0Var.d = this.d;
        ia0Var.e = this.e;
        ia0Var.f = this.f;
        ia0Var.g = this.g;
        ia0Var.h = this.h;
        ia0Var.i = this.i;
        ia0Var.j = this.j;
        ia0Var.k = this.k;
        ia0Var.l = this.l;
        ia0Var.m = (byte) 7;
        return ia0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iz2)) {
            return false;
        }
        ja0 ja0Var = (ja0) ((iz2) obj);
        if (!this.a.equals(ja0Var.a) || !this.b.equals(ja0Var.b)) {
            return false;
        }
        String str = ja0Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != ja0Var.d) {
            return false;
        }
        Long l = ja0Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != ja0Var.f || !this.g.equals(ja0Var.g)) {
            return false;
        }
        jb0 jb0Var = ja0Var.h;
        jb0 jb0Var2 = this.h;
        if (jb0Var2 == null) {
            if (jb0Var != null) {
                return false;
            }
        } else if (!jb0Var2.equals(jb0Var)) {
            return false;
        }
        ib0 ib0Var = ja0Var.i;
        ib0 ib0Var2 = this.i;
        if (ib0Var2 == null) {
            if (ib0Var != null) {
                return false;
            }
        } else if (!ib0Var2.equals(ib0Var)) {
            return false;
        }
        na0 na0Var = ja0Var.j;
        na0 na0Var2 = this.j;
        if (na0Var2 == null) {
            if (na0Var != null) {
                return false;
            }
        } else if (!na0Var2.equals(na0Var)) {
            return false;
        }
        List list = ja0Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == ja0Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        jb0 jb0Var = this.h;
        int hashCode4 = (hashCode3 ^ (jb0Var == null ? 0 : jb0Var.hashCode())) * 1000003;
        ib0 ib0Var = this.i;
        int hashCode5 = (hashCode4 ^ (ib0Var == null ? 0 : ib0Var.hashCode())) * 1000003;
        na0 na0Var = this.j;
        int hashCode6 = (hashCode5 ^ (na0Var == null ? 0 : na0Var.hashCode())) * 1000003;
        List list = this.k;
        return ((hashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.a);
        sb.append(", identifier=");
        sb.append(this.b);
        sb.append(", appQualitySessionId=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", endedAt=");
        sb.append(this.e);
        sb.append(", crashed=");
        sb.append(this.f);
        sb.append(", app=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.h);
        sb.append(", os=");
        sb.append(this.i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.k);
        sb.append(", generatorType=");
        return dja.k(sb, this.l, "}");
    }
}
