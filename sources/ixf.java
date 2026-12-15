// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ixf implements dtd {
    public transient rff a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        pxf pxfVar = (pxf) this;
        e3 e3Var2 = new e3(pxfVar, pxfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        rff rffVar = this.a;
        if (rffVar != null) {
            return rffVar;
        }
        pxf pxfVar = (pxf) this;
        rff rffVar2 = new rff(pxfVar, pxfVar.c);
        this.a = rffVar2;
        return rffVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dtd) {
            return a().equals(((ixf) ((dtd) obj)).a());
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
