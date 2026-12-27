// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class plb {
    public final String a;
    public final String b;
    public final qlb c;

    public plb(String str, String str2, qlb qlbVar) {
        this.a = str;
        this.b = str2;
        this.c = qlbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof plb)) {
            return false;
        }
        plb plbVar = (plb) obj;
        return this.a.equals(plbVar.a) && this.b.equals(plbVar.b) && this.c.equals(plbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
