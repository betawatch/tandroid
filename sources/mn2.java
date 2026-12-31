// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mn2 extends fp5 {
    public final String b;
    public final String c;
    public final String d;

    public mn2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mn2.class != obj.getClass()) {
            return false;
        }
        mn2 mn2Var = (mn2) obj;
        return this.c.equals(mn2Var.c) && this.b.equals(mn2Var.b) && Objects.equals(this.d, mn2Var.d);
    }

    public final int hashCode() {
        int k = os2.k(os2.k(527, 31, this.b), 31, this.c);
        String str = this.d;
        return k + (str != null ? str.hashCode() : 0);
    }

    @Override // fp5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
