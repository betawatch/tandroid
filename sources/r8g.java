// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class r8g implements p4e {
    public transient brf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        y8g y8gVar = (y8g) this;
        e3 e3Var2 = new e3(y8gVar, y8gVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        brf brfVar = this.a;
        if (brfVar != null) {
            return brfVar;
        }
        y8g y8gVar = (y8g) this;
        brf brfVar2 = new brf(y8gVar, y8gVar.c);
        this.a = brfVar2;
        return brfVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p4e) {
            return a().equals(((r8g) ((p4e) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((cu2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((cu2) ((e3) a()).d).toString();
    }
}
