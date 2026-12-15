// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class blc extends js5 {
    public final String b;
    public final String c;

    public blc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || blc.class != obj.getClass()) {
            return false;
        }
        blc blcVar = (blc) obj;
        return this.a.equals(blcVar.a) && Objects.equals(this.b, blcVar.b) && this.c.equals(blcVar.c);
    }

    public final int hashCode() {
        int h = zu2.h(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((h + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // js5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
