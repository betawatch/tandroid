// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bbd {
    public final ho a;
    public final l94 b;

    public /* synthetic */ bbd(ho hoVar, l94 l94Var) {
        this.a = hoVar;
        this.b = l94Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bbd)) {
            return false;
        }
        bbd bbdVar = (bbd) obj;
        return nze.a(this.a, bbdVar.a) && nze.a(this.b, bbdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        wn4 wn4Var = new wn4(this);
        wn4Var.a(this.a, "key");
        wn4Var.a(this.b, "feature");
        return wn4Var.toString();
    }
}
