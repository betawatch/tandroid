// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class bpf implements vkd {
    public transient l7f a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        ipf ipfVar = (ipf) this;
        e3 e3Var2 = new e3(ipfVar, ipfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        l7f l7fVar = this.a;
        if (l7fVar != null) {
            return l7fVar;
        }
        ipf ipfVar = (ipf) this;
        l7f l7fVar2 = new l7f(ipfVar, ipfVar.c);
        this.a = l7fVar2;
        return l7fVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vkd) {
            return a().equals(((bpf) ((vkd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((up2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((up2) ((e3) a()).d).toString();
    }
}
