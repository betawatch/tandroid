// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class kdg implements qkg {
    public transient ibg a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        mdg mdgVar = (mdg) this;
        e3 e3Var2 = new e3(mdgVar, mdgVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ibg ibgVar = this.a;
        if (ibgVar != null) {
            return ibgVar;
        }
        mdg mdgVar = (mdg) this;
        ibg ibgVar2 = new ibg(mdgVar, mdgVar.c);
        this.a = ibgVar2;
        return ibgVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qkg) {
            return a().equals(((kdg) ((qkg) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((ir2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((ir2) ((e3) a()).d).toString();
    }
}
