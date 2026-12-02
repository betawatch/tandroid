// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class dk1 {
    public static final ck1 b = new ck1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof dk1) {
            return this.a.equals(((dk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof bk1) {
            return ((bk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
