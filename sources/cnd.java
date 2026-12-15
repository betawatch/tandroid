// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class cnd implements lud {
    public transient ykd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        end endVar = (end) this;
        e3 e3Var2 = new e3(endVar, endVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ykd ykdVar = this.a;
        if (ykdVar != null) {
            return ykdVar;
        }
        end endVar = (end) this;
        ykd ykdVar2 = new ykd(endVar, endVar.c);
        this.a = ykdVar2;
        return ykdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lud) {
            return a().equals(((cnd) ((lud) obj)).a());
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
