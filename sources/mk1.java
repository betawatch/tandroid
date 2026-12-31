// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mk1 {
    public static final lk1 b = new lk1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof mk1) {
            return this.a.equals(((mk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof kk1) {
            return ((kk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
