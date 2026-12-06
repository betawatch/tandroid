// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class mkd implements wrd {
    public transient iid a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        okd okdVar = (okd) this;
        e3 e3Var2 = new e3(okdVar, okdVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        iid iidVar = this.a;
        if (iidVar != null) {
            return iidVar;
        }
        okd okdVar = (okd) this;
        iid iidVar2 = new iid(okdVar, okdVar.c);
        this.a = iidVar2;
        return iidVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wrd) {
            return a().equals(((mkd) ((wrd) obj)).a());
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
