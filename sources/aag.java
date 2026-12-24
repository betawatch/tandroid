// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class aag implements y5e {
    public transient ksf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        hag hagVar = (hag) this;
        e3 e3Var2 = new e3(hagVar, hagVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ksf ksfVar = this.a;
        if (ksfVar != null) {
            return ksfVar;
        }
        hag hagVar = (hag) this;
        ksf ksfVar2 = new ksf(hagVar, hagVar.c);
        this.a = ksfVar2;
        return ksfVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y5e) {
            return a().equals(((aag) ((y5e) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((eu2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((eu2) ((e3) a()).d).toString();
    }
}
