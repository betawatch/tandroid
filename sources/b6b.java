// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class b6b {
    public final String a;
    public final String b;
    public final c6b c;

    public b6b(String str, String str2, c6b c6bVar) {
        this.a = str;
        this.b = str2;
        this.c = c6bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b6b)) {
            return false;
        }
        b6b b6bVar = (b6b) obj;
        return this.a.equals(b6bVar.a) && this.b.equals(b6bVar.b) && this.c.equals(b6bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
