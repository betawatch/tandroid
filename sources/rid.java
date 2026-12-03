// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class rid implements bqd {
    public transient ngd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        tid tidVar = (tid) this;
        e3 e3Var2 = new e3(tidVar, tidVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ngd ngdVar = this.a;
        if (ngdVar != null) {
            return ngdVar;
        }
        tid tidVar = (tid) this;
        ngd ngdVar2 = new ngd(tidVar, tidVar.c);
        this.a = ngdVar2;
        return ngdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqd) {
            return a().equals(((rid) ((bqd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((br2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((br2) ((e3) a()).d).toString();
    }
}
