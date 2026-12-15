// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class exf implements zsd {
    public transient nff a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        lxf lxfVar = (lxf) this;
        e3 e3Var2 = new e3(lxfVar, lxfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        nff nffVar = this.a;
        if (nffVar != null) {
            return nffVar;
        }
        lxf lxfVar = (lxf) this;
        nff nffVar2 = new nff(lxfVar, lxfVar.c);
        this.a = nffVar2;
        return nffVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zsd) {
            return a().equals(((exf) ((zsd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((wr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wr2) ((e3) a()).d).toString();
    }
}
