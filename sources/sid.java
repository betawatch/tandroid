// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class sid implements cqd {
    public transient ogd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        uid uidVar = (uid) this;
        e3 e3Var2 = new e3(uidVar, uidVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ogd ogdVar = this.a;
        if (ogdVar != null) {
            return ogdVar;
        }
        uid uidVar = (uid) this;
        ogd ogdVar2 = new ogd(uidVar, uidVar.c);
        this.a = ogdVar2;
        return ogdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cqd) {
            return a().equals(((sid) ((cqd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((br2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((br2) ((e3) a()).d).toString();
    }
}
