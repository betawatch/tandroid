// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class thf extends hn5 {
    public final String b;
    public final String c;

    public thf(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || thf.class != obj.getClass()) {
            return false;
        }
        thf thfVar = (thf) obj;
        return this.a.equals(thfVar.a) && Objects.equals(this.b, thfVar.b) && this.c.equals(thfVar.c);
    }

    public final int hashCode() {
        int k = sr2.k(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((k + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // hn5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
