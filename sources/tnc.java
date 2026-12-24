// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tnc extends us5 {
    public final String b;
    public final String c;

    public tnc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tnc.class != obj.getClass()) {
            return false;
        }
        tnc tncVar = (tnc) obj;
        return this.a.equals(tncVar.a) && Objects.equals(this.b, tncVar.b) && this.c.equals(tncVar.c);
    }

    public final int hashCode() {
        int h = xu2.h(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((h + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // us5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
