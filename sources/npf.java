// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class npf implements hld {
    public transient x7f a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        upf upfVar = (upf) this;
        e3 e3Var2 = new e3(upfVar, upfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        x7f x7fVar = this.a;
        if (x7fVar != null) {
            return x7fVar;
        }
        upf upfVar = (upf) this;
        x7f x7fVar2 = new x7f(upfVar, upfVar.c);
        this.a = x7fVar2;
        return x7fVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hld) {
            return a().equals(((npf) ((hld) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((rq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((rq2) ((e3) a()).d).toString();
    }
}
