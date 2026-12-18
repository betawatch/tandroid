// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class oxd implements t4e {
    public transient nvd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        qxd qxdVar = (qxd) this;
        e3 e3Var2 = new e3(qxdVar, qxdVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        nvd nvdVar = this.a;
        if (nvdVar != null) {
            return nvdVar;
        }
        qxd qxdVar = (qxd) this;
        nvd nvdVar2 = new nvd(qxdVar, qxdVar.c);
        this.a = nvdVar2;
        return nvdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t4e) {
            return a().equals(((oxd) ((t4e) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((bt2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((bt2) ((e3) a()).d).toString();
    }
}
