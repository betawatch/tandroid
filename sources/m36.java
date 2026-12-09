// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class m36 implements Comparable {
    public static final m36 b = new m36();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        m36 m36Var = (m36) obj;
        m36Var.getClass();
        return this.a - m36Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        m36 m36Var = obj instanceof m36 ? (m36) obj : null;
        return m36Var != null && this.a == m36Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
