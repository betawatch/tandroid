// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qec extends zn5 {
    public final String b;
    public final String c;

    public qec(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qec.class != obj.getClass()) {
            return false;
        }
        qec qecVar = (qec) obj;
        return this.a.equals(qecVar.a) && Objects.equals(this.b, qecVar.b) && this.c.equals(qecVar.c);
    }

    public final int hashCode() {
        int j = ls2.j(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // zn5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
