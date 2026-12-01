// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class thd implements cpd {
    public transient pfd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        vhd vhdVar = (vhd) this;
        e3 e3Var2 = new e3(vhdVar, vhdVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        pfd pfdVar = this.a;
        if (pfdVar != null) {
            return pfdVar;
        }
        vhd vhdVar = (vhd) this;
        pfd pfdVar2 = new pfd(vhdVar, vhdVar.c);
        this.a = pfdVar2;
        return pfdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cpd) {
            return a().equals(((thd) ((cpd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((oq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((oq2) ((e3) a()).d).toString();
    }
}
