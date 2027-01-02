// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class tkg implements zrg {
    public transient sig a;
    public transient f3 b;

    public final Map a() {
        f3 f3Var = this.b;
        if (f3Var != null) {
            return f3Var;
        }
        vkg vkgVar = (vkg) this;
        f3 f3Var2 = new f3(vkgVar, vkgVar.c, (byte) 2);
        this.b = f3Var2;
        return f3Var2;
    }

    public final Set b() {
        sig sigVar = this.a;
        if (sigVar != null) {
            return sigVar;
        }
        vkg vkgVar = (vkg) this;
        sig sigVar2 = new sig(vkgVar, vkgVar.c);
        this.a = sigVar2;
        return sigVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zrg) {
            return a().equals(((tkg) ((zrg) obj)).a());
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
