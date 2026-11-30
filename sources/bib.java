// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bib {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ bib(j00 j00Var) {
        this.a = j00Var.a;
        this.b = j00Var.b;
        this.c = j00Var.c;
    }

    public final tlf a() {
        km2 km2Var = new km2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        km2Var.b = bool;
        km2Var.c = Boolean.valueOf(this.a);
        km2Var.d = Boolean.valueOf(this.b);
        km2Var.e = bool;
        km2Var.f = Boolean.valueOf(this.c);
        return new tlf(km2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bib)) {
            return false;
        }
        bib bibVar = (bib) obj;
        return this.a == bibVar.a && this.b == bibVar.b && this.c == bibVar.c && nze.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
