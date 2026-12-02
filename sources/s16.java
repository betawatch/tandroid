// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class s16 implements Comparable {
    public static final s16 b = new s16();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        s16 s16Var = (s16) obj;
        s16Var.getClass();
        return this.a - s16Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        s16 s16Var = obj instanceof s16 ? (s16) obj : null;
        return s16Var != null && this.a == s16Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
