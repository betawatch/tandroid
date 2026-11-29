// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uk {
    public final long a;
    public final cvb b;
    public final int c;
    public final s17 d;
    public final long e;
    public final cvb f;
    public final int g;
    public final s17 h;
    public final long i;
    public final long j;

    public uk(long j, cvb cvbVar, int i, s17 s17Var, long j2, cvb cvbVar2, int i2, s17 s17Var2, long j3, long j4) {
        this.a = j;
        this.b = cvbVar;
        this.c = i;
        this.d = s17Var;
        this.e = j2;
        this.f = cvbVar2;
        this.g = i2;
        this.h = s17Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uk.class != obj.getClass()) {
            return false;
        }
        uk ukVar = (uk) obj;
        return this.a == ukVar.a && this.c == ukVar.c && this.e == ukVar.e && this.g == ukVar.g && this.i == ukVar.i && this.j == ukVar.j && this.b.equals(ukVar.b) && Objects.equals(this.d, ukVar.d) && Objects.equals(this.f, ukVar.f) && Objects.equals(this.h, ukVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
