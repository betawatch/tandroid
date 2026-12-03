// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class k90 extends x13 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final l90 g;
    public final ka0 h;
    public final ja0 i;
    public final o90 j;
    public final List k;
    public final int l;

    public k90(String str, String str2, String str3, long j, Long l, boolean z, l90 l90Var, ka0 ka0Var, ja0 ja0Var, o90 o90Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = l90Var;
        this.h = ka0Var;
        this.i = ja0Var;
        this.j = o90Var;
        this.k = list;
        this.l = i;
    }

    public final j90 a() {
        j90 j90Var = new j90();
        j90Var.a = this.a;
        j90Var.b = this.b;
        j90Var.c = this.c;
        j90Var.d = this.d;
        j90Var.e = this.e;
        j90Var.f = this.f;
        j90Var.g = this.g;
        j90Var.h = this.h;
        j90Var.i = this.i;
        j90Var.j = this.j;
        j90Var.k = this.k;
        j90Var.l = this.l;
        j90Var.m = (byte) 7;
        return j90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x13)) {
            return false;
        }
        k90 k90Var = (k90) ((x13) obj);
        if (!this.a.equals(k90Var.a) || !this.b.equals(k90Var.b)) {
            return false;
        }
        String str = k90Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != k90Var.d) {
            return false;
        }
        Long l = k90Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != k90Var.f || !this.g.equals(k90Var.g)) {
            return false;
        }
        ka0 ka0Var = k90Var.h;
        ka0 ka0Var2 = this.h;
        if (ka0Var2 == null) {
            if (ka0Var != null) {
                return false;
            }
        } else if (!ka0Var2.equals(ka0Var)) {
            return false;
        }
        ja0 ja0Var = k90Var.i;
        ja0 ja0Var2 = this.i;
        if (ja0Var2 == null) {
            if (ja0Var != null) {
                return false;
            }
        } else if (!ja0Var2.equals(ja0Var)) {
            return false;
        }
        o90 o90Var = k90Var.j;
        o90 o90Var2 = this.j;
        if (o90Var2 == null) {
            if (o90Var != null) {
                return false;
            }
        } else if (!o90Var2.equals(o90Var)) {
            return false;
        }
        List list = k90Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == k90Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        ka0 ka0Var = this.h;
        int hashCode4 = (hashCode3 ^ (ka0Var == null ? 0 : ka0Var.hashCode())) * 1000003;
        ja0 ja0Var = this.i;
        int hashCode5 = (hashCode4 ^ (ja0Var == null ? 0 : ja0Var.hashCode())) * 1000003;
        o90 o90Var = this.j;
        int hashCode6 = (hashCode5 ^ (o90Var == null ? 0 : o90Var.hashCode())) * 1000003;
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
        return dn9.l(sb, this.l, "}");
    }
}
