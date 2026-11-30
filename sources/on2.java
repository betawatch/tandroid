// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class on2 extends zn5 {
    public final String b;
    public final String c;
    public final String d;

    public on2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || on2.class != obj.getClass()) {
            return false;
        }
        on2 on2Var = (on2) obj;
        return this.c.equals(on2Var.c) && this.b.equals(on2Var.b) && Objects.equals(this.d, on2Var.d);
    }

    public final int hashCode() {
        int j = ls2.j(ls2.j(527, 31, this.b), 31, this.c);
        String str = this.d;
        return j + (str != null ? str.hashCode() : 0);
    }

    @Override // zn5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
