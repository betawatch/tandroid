// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sj5 {
    public final np4 a;
    public final String b;
    public final String c;

    public sj5(np4 np4Var, String str, String str2) {
        mp4 a = np4Var.a();
        a.a = null;
        a.l = null;
        this.a = new np4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj5)) {
            return false;
        }
        sj5 sj5Var = (sj5) obj;
        return this.a.equals(sj5Var.a) && Objects.equals(this.b, sj5Var.b) && Objects.equals(this.c, sj5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
