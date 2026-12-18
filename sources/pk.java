// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pk {
    public final long a;
    public final uac b;
    public final int c;
    public final sb7 d;
    public final long e;
    public final uac f;
    public final int g;
    public final sb7 h;
    public final long i;
    public final long j;

    public pk(long j, uac uacVar, int i, sb7 sb7Var, long j2, uac uacVar2, int i2, sb7 sb7Var2, long j3, long j4) {
        this.a = j;
        this.b = uacVar;
        this.c = i;
        this.d = sb7Var;
        this.e = j2;
        this.f = uacVar2;
        this.g = i2;
        this.h = sb7Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pk.class != obj.getClass()) {
            return false;
        }
        pk pkVar = (pk) obj;
        return this.a == pkVar.a && this.c == pkVar.c && this.e == pkVar.e && this.g == pkVar.g && this.i == pkVar.i && this.j == pkVar.j && this.b.equals(pkVar.b) && Objects.equals(this.d, pkVar.d) && Objects.equals(this.f, pkVar.f) && Objects.equals(this.h, pkVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
