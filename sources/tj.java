// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tj {
    public final long a;
    public final qub b;
    public final int c;
    public final z07 d;
    public final long e;
    public final qub f;
    public final int g;
    public final z07 h;
    public final long i;
    public final long j;

    public tj(long j, qub qubVar, int i, z07 z07Var, long j2, qub qubVar2, int i2, z07 z07Var2, long j3, long j4) {
        this.a = j;
        this.b = qubVar;
        this.c = i;
        this.d = z07Var;
        this.e = j2;
        this.f = qubVar2;
        this.g = i2;
        this.h = z07Var2;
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
