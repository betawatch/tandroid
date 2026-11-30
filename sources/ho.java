// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ho {
    public final int a;
    public final zn b;
    public final wn c;
    public final String d;

    public ho(zn znVar, wn wnVar, String str) {
        this.b = znVar;
        this.c = wnVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{znVar, wnVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ho)) {
            return false;
        }
        ho hoVar = (ho) obj;
        return nze.a(this.b, hoVar.b) && nze.a(this.c, hoVar.c) && nze.a(this.d, hoVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
