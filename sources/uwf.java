// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class uwf implements psd {
    public transient dff a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        bxf bxfVar = (bxf) this;
        e3 e3Var2 = new e3(bxfVar, bxfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        dff dffVar = this.a;
        if (dffVar != null) {
            return dffVar;
        }
        bxf bxfVar = (bxf) this;
        dff dffVar2 = new dff(bxfVar, bxfVar.c);
        this.a = dffVar2;
        return dffVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof psd) {
            return a().equals(((uwf) ((psd) obj)).a());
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
