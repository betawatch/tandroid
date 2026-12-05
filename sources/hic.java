// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hic extends zp5 {
    public final String b;
    public final String c;

    public hic(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hic.class != obj.getClass()) {
            return false;
        }
        hic hicVar = (hic) obj;
        return this.a.equals(hicVar.a) && Objects.equals(this.b, hicVar.b) && this.c.equals(hicVar.c);
    }

    public final int hashCode() {
        int j = zt2.j(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // zp5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
