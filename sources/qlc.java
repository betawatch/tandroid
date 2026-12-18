// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qlc {
    public final int a;
    public final String b;
    public final String c;
    public final int d;

    public qlc(int i, int i2, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
    }

    public final jr a() {
        jr jrVar = new jr();
        jrVar.a = this.a;
        jrVar.c = this.b;
        jrVar.d = this.c;
        jrVar.b = this.d;
        return jrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qlc)) {
            return false;
        }
        qlc qlcVar = (qlc) obj;
        return this.a == qlcVar.a && Objects.equals(this.b, qlcVar.b) && Objects.equals(this.c, qlcVar.c) && this.d == qlcVar.d;
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.d;
    }

    public final String toString() {
        return "TransformationRequest{outputHeight=" + this.a + ", audioMimeType='" + this.b + "', videoMimeType='" + this.c + "', hdrMode=" + this.d + '}';
    }
}
