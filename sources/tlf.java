// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tlf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ tlf(km2 km2Var) {
        this.a = (Boolean) km2Var.b;
        this.b = (Boolean) km2Var.c;
        this.c = (Boolean) km2Var.d;
        this.d = (Boolean) km2Var.e;
        this.e = (Boolean) km2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tlf)) {
            return false;
        }
        tlf tlfVar = (tlf) obj;
        return nze.a(this.a, tlfVar.a) && nze.a(this.b, tlfVar.b) && nze.a(this.c, tlfVar.c) && nze.a(this.d, tlfVar.d) && nze.a(this.e, tlfVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
