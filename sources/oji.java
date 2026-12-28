// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class oji implements lfg {
    public transient y1i a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        vji vjiVar = (vji) this;
        e3 e3Var2 = new e3(vjiVar, vjiVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        y1i y1iVar = this.a;
        if (y1iVar != null) {
            return y1iVar;
        }
        vji vjiVar = (vji) this;
        y1i y1iVar2 = new y1i(vjiVar, vjiVar.c);
        this.a = y1iVar2;
        return y1iVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lfg) {
            return a().equals(((oji) ((lfg) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((hr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((hr2) ((e3) a()).d).toString();
    }
}
