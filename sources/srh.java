// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class srh implements qnf {
    public transient bah a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        zrh zrhVar = (zrh) this;
        e3 e3Var2 = new e3(zrhVar, zrhVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        bah bahVar = this.a;
        if (bahVar != null) {
            return bahVar;
        }
        zrh zrhVar = (zrh) this;
        bah bahVar2 = new bah(zrhVar, zrhVar.c);
        this.a = bahVar2;
        return bahVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qnf) {
            return a().equals(((srh) ((qnf) obj)).a());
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
