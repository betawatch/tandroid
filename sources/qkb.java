// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qkb {
    public final String a;
    public final String b;
    public final rkb c;

    public qkb(String str, String str2, rkb rkbVar) {
        this.a = str;
        this.b = str2;
        this.c = rkbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qkb)) {
            return false;
        }
        qkb qkbVar = (qkb) obj;
        return this.a.equals(qkbVar.a) && this.b.equals(qkbVar.b) && this.c.equals(qkbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
