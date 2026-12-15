// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class gxf implements btd {
    public transient pff a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        nxf nxfVar = (nxf) this;
        e3 e3Var2 = new e3(nxfVar, nxfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        pff pffVar = this.a;
        if (pffVar != null) {
            return pffVar;
        }
        nxf nxfVar = (nxf) this;
        pff pffVar2 = new pff(nxfVar, nxfVar.c);
        this.a = pffVar2;
        return pffVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof btd) {
            return a().equals(((gxf) ((btd) obj)).a());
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
