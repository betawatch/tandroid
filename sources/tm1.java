// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tm1 {
    public static final sm1 b = new sm1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof tm1) {
            return this.a.equals(((tm1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof rm1) {
            return ((rm1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
