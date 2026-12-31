// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class uhf extends fp5 {
    public final String b;
    public final String c;

    public uhf(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uhf.class != obj.getClass()) {
            return false;
        }
        uhf uhfVar = (uhf) obj;
        return this.a.equals(uhfVar.a) && Objects.equals(this.b, uhfVar.b) && this.c.equals(uhfVar.c);
    }

    public final int hashCode() {
        int k = os2.k(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((k + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // fp5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
