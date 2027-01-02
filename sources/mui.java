// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class mui implements pqg {
    public transient zci a;
    public transient f3 b;

    public final Map a() {
        f3 f3Var = this.b;
        if (f3Var != null) {
            return f3Var;
        }
        tui tuiVar = (tui) this;
        f3 f3Var2 = new f3(tuiVar, tuiVar.c, (byte) 1);
        this.b = f3Var2;
        return f3Var2;
    }

    public final Set b() {
        zci zciVar = this.a;
        if (zciVar != null) {
            return zciVar;
        }
        tui tuiVar = (tui) this;
        zci zciVar2 = new zci(tuiVar, tuiVar.c);
        this.a = zciVar2;
        return zciVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pqg) {
            return a().equals(((mui) ((pqg) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((wo2) ((f3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wo2) ((f3) a()).d).toString();
    }
}
