// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ruf implements lqd {
    public transient adf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        yuf yufVar = (yuf) this;
        e3 e3Var2 = new e3(yufVar, yufVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        adf adfVar = this.a;
        if (adfVar != null) {
            return adfVar;
        }
        yuf yufVar = (yuf) this;
        adf adfVar2 = new adf(yufVar, yufVar.c);
        this.a = adfVar2;
        return adfVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lqd) {
            return a().equals(((ruf) ((lqd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((gr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((gr2) ((e3) a()).d).toString();
    }
}
