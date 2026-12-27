// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gfe extends zx5 {
    public final String b;
    public final String c;

    public gfe(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gfe.class != obj.getClass()) {
            return false;
        }
        gfe gfeVar = (gfe) obj;
        return this.a.equals(gfeVar.a) && Objects.equals(this.b, gfeVar.b) && this.c.equals(gfeVar.c);
    }

    public final int hashCode() {
        int k = sw2.k(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((k + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // zx5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
