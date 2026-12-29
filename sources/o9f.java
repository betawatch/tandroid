// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o9f extends ms5 {
    public final String b;
    public final String c;

    public o9f(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o9f.class != obj.getClass()) {
            return false;
        }
        o9f o9fVar = (o9f) obj;
        return this.a.equals(o9fVar.a) && Objects.equals(this.b, o9fVar.b) && this.c.equals(o9fVar.c);
    }

    public final int hashCode() {
        int k = eu2.k(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((k + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // ms5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
