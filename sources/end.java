// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class end implements nud {
    public transient ald a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        gnd gndVar = (gnd) this;
        e3 e3Var2 = new e3(gndVar, gndVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ald aldVar = this.a;
        if (aldVar != null) {
            return aldVar;
        }
        gnd gndVar = (gnd) this;
        ald aldVar2 = new ald(gndVar, gndVar.c);
        this.a = aldVar2;
        return aldVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nud) {
            return a().equals(((end) ((nud) obj)).a());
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
