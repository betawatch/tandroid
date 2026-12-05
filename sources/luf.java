// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class luf implements hqd {
    public transient ucf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        suf sufVar = (suf) this;
        e3 e3Var2 = new e3(sufVar, sufVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ucf ucfVar = this.a;
        if (ucfVar != null) {
            return ucfVar;
        }
        suf sufVar = (suf) this;
        ucf ucfVar2 = new ucf(sufVar, sufVar.c);
        this.a = ucfVar2;
        return ucfVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hqd) {
            return a().equals(((luf) ((hqd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((cr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((cr2) ((e3) a()).d).toString();
    }
}
