// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ou6 {
    public final boolean a;
    public final String b;
    public final String c;

    public ou6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ou6.class != obj.getClass()) {
            return false;
        }
        ou6 ou6Var = (ou6) obj;
        return this.a == ou6Var.a && Objects.equals(this.b, ou6Var.b) && Objects.equals(this.c, ou6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
