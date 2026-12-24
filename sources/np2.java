// default package

import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class np2 extends us5 {
    public final String b;
    public final String c;
    public final String d;

    public np2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || np2.class != obj.getClass()) {
            return false;
        }
        np2 np2Var = (np2) obj;
        return this.c.equals(np2Var.c) && this.b.equals(np2Var.b) && Objects.equals(this.d, np2Var.d);
    }

    public final int hashCode() {
        int h = xu2.h(xu2.h(527, 31, this.b), 31, this.c);
        String str = this.d;
        return h + (str != null ? str.hashCode() : 0);
    }

    @Override // us5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
