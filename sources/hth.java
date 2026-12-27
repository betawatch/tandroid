// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class hth implements fpf {
    public transient qbh a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        oth othVar = (oth) this;
        e3 e3Var2 = new e3(othVar, othVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        qbh qbhVar = this.a;
        if (qbhVar != null) {
            return qbhVar;
        }
        oth othVar = (oth) this;
        qbh qbhVar2 = new qbh(othVar, othVar.c);
        this.a = qbhVar2;
        return qbhVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fpf) {
            return a().equals(((hth) ((fpf) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((wt2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wt2) ((e3) a()).d).toString();
    }
}
