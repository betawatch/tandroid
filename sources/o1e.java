// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class o1e {
    public final sef a;
    public final Boolean b;
    public final tlf c;

    public /* synthetic */ o1e(jwd jwdVar) {
        this.a = (sef) jwdVar.b;
        this.b = (Boolean) jwdVar.c;
        this.c = (tlf) jwdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o1e)) {
            return false;
        }
        o1e o1eVar = (o1e) obj;
        return nze.a(this.a, o1eVar.a) && nze.a(this.b, o1eVar.b) && nze.a(null, null) && nze.a(this.c, o1eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
