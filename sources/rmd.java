// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class rmd implements ztd {
    public transient nkd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        tmd tmdVar = (tmd) this;
        e3 e3Var2 = new e3(tmdVar, tmdVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        nkd nkdVar = this.a;
        if (nkdVar != null) {
            return nkdVar;
        }
        tmd tmdVar = (tmd) this;
        nkd nkdVar2 = new nkd(tmdVar, tmdVar.c);
        this.a = nkdVar2;
        return nkdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ztd) {
            return a().equals(((rmd) ((ztd) obj)).a());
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
