// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qk1 {
    public static final pk1 b = new pk1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof qk1) {
            return this.a.equals(((qk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof ok1) {
            return ((ok1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
