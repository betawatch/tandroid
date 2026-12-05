// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
