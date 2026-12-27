// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class uhf implements apf {
    public transient tff a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        whf whfVar = (whf) this;
        e3 e3Var2 = new e3(whfVar, whfVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        tff tffVar = this.a;
        if (tffVar != null) {
            return tffVar;
        }
        whf whfVar = (whf) this;
        tff tffVar2 = new tff(whfVar, whfVar.c);
        this.a = tffVar2;
        return tffVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof apf) {
            return a().equals(((uhf) ((apf) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((vt2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((vt2) ((e3) a()).d).toString();
    }
}
