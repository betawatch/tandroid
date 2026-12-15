// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class and implements jud {
    public transient wkd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        cnd cndVar = (cnd) this;
        e3 e3Var2 = new e3(cndVar, cndVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        wkd wkdVar = this.a;
        if (wkdVar != null) {
            return wkdVar;
        }
        cnd cndVar = (cnd) this;
        wkd wkdVar2 = new wkd(cndVar, cndVar.c);
        this.a = wkdVar2;
        return wkdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jud) {
            return a().equals(((and) ((jud) obj)).a());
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
