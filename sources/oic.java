// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oic extends gq5 {
    public final String b;
    public final String c;

    public oic(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oic.class != obj.getClass()) {
            return false;
        }
        oic oicVar = (oic) obj;
        return this.a.equals(oicVar.a) && Objects.equals(this.b, oicVar.b) && this.c.equals(oicVar.c);
    }

    public final int hashCode() {
        int i = gu2.i(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // gq5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
