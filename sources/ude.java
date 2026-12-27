// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ude extends xx5 {
    public final String b;
    public final String c;

    public ude(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ude.class != obj.getClass()) {
            return false;
        }
        ude udeVar = (ude) obj;
        return this.a.equals(udeVar.a) && Objects.equals(this.b, udeVar.b) && this.c.equals(udeVar.c);
    }

    public final int hashCode() {
        int k = rw2.k(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((k + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // xx5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
