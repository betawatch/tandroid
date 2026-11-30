// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class iyd {
    public final f2f a;
    public final Boolean b;
    public final q6f c;

    public /* synthetic */ iyd(jwd jwdVar) {
        this.a = (f2f) jwdVar.b;
        this.b = (Boolean) jwdVar.c;
        this.c = (q6f) jwdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iyd)) {
            return false;
        }
        iyd iydVar = (iyd) obj;
        return nze.a(this.a, iydVar.a) && nze.a(this.b, iydVar.b) && nze.a(null, null) && nze.a(this.c, iydVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
