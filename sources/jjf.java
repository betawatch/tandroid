// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class jjf implements pqf {
    public transient ihf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        ljf ljfVar = (ljf) this;
        e3 e3Var2 = new e3(ljfVar, ljfVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ihf ihfVar = this.a;
        if (ihfVar != null) {
            return ihfVar;
        }
        ljf ljfVar = (ljf) this;
        ihf ihfVar2 = new ihf(ljfVar, ljfVar.c);
        this.a = ihfVar2;
        return ihfVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pqf) {
            return a().equals(((jjf) ((pqf) obj)).a());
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
