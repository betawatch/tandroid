// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c26 implements Comparable {
    public static final c26 b = new c26();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c26 c26Var = (c26) obj;
        c26Var.getClass();
        return this.a - c26Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        c26 c26Var = obj instanceof c26 ? (c26) obj : null;
        return c26Var != null && this.a == c26Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
