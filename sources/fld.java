// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class fld implements osd {
    public transient bjd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        hld hldVar = (hld) this;
        e3 e3Var2 = new e3(hldVar, hldVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        bjd bjdVar = this.a;
        if (bjdVar != null) {
            return bjdVar;
        }
        hld hldVar = (hld) this;
        bjd bjdVar2 = new bjd(hldVar, hldVar.c);
        this.a = bjdVar2;
        return bjdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof osd) {
            return a().equals(((fld) ((osd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((lr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((lr2) ((e3) a()).d).toString();
    }
}
