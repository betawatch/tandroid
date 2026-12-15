// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ccb {
    public final String a;
    public final String b;
    public final dcb c;

    public ccb(String str, String str2, dcb dcbVar) {
        this.a = str;
        this.b = str2;
        this.c = dcbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ccb)) {
            return false;
        }
        ccb ccbVar = (ccb) obj;
        return this.a.equals(ccbVar.a) && this.b.equals(ccbVar.b) && this.c.equals(ccbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
