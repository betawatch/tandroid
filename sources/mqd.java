// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class mqd implements wxd {
    public transient iod a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        oqd oqdVar = (oqd) this;
        e3 e3Var2 = new e3(oqdVar, oqdVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        iod iodVar = this.a;
        if (iodVar != null) {
            return iodVar;
        }
        oqd oqdVar = (oqd) this;
        iod iodVar2 = new iod(oqdVar, oqdVar.c);
        this.a = iodVar2;
        return iodVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wxd) {
            return a().equals(((mqd) ((wxd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((ur2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((ur2) ((e3) a()).d).toString();
    }
}
