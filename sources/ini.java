// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ini implements fjg {
    public transient r5i a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        pni pniVar = (pni) this;
        e3 e3Var2 = new e3(pniVar, pniVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        r5i r5iVar = this.a;
        if (r5iVar != null) {
            return r5iVar;
        }
        pni pniVar = (pni) this;
        r5i r5iVar2 = new r5i(pniVar, pniVar.c);
        this.a = r5iVar2;
        return r5iVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fjg) {
            return a().equals(((ini) ((fjg) obj)).a());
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
