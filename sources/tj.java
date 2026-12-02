// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tj {
    public final long a;
    public final exb b;
    public final int c;
    public final y27 d;
    public final long e;
    public final exb f;
    public final int g;
    public final y27 h;
    public final long i;
    public final long j;

    public tj(long j, exb exbVar, int i, y27 y27Var, long j2, exb exbVar2, int i2, y27 y27Var2, long j3, long j4) {
        this.a = j;
        this.b = exbVar;
        this.c = i;
        this.d = y27Var;
        this.e = j2;
        this.f = exbVar2;
        this.g = i2;
        this.h = y27Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tj.class != obj.getClass()) {
            return false;
        }
        tj tjVar = (tj) obj;
        return this.a == tjVar.a && this.c == tjVar.c && this.e == tjVar.e && this.g == tjVar.g && this.i == tjVar.i && this.j == tjVar.j && this.b.equals(tjVar.b) && Objects.equals(this.d, tjVar.d) && Objects.equals(this.f, tjVar.f) && Objects.equals(this.h, tjVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
