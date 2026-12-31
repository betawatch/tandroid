// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class i16 implements Comparable {
    public static final i16 b = new i16();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i16 i16Var = (i16) obj;
        i16Var.getClass();
        return this.a - i16Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        i16 i16Var = obj instanceof i16 ? (i16) obj : null;
        return i16Var != null && this.a == i16Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
