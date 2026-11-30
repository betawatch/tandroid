// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a0f {
    public final qze a;
    public final Integer b;

    public /* synthetic */ a0f(gbb gbbVar) {
        this.a = (qze) gbbVar.b;
        this.b = (Integer) gbbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0f)) {
            return false;
        }
        a0f a0fVar = (a0f) obj;
        return nze.a(this.a, a0fVar.a) && nze.a(this.b, a0fVar.b) && nze.a(null, null) && nze.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
