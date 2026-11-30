// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class c6c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final r5c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = egc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public c6c(r5c r5cVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = r5cVar.a;
        this.a = i2;
        boolean z2 = false;
        u0f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = r5cVar;
        if (z && i2 > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c6c.class != obj.getClass()) {
            return false;
        }
        c6c c6cVar = (c6c) obj;
        return this.c == c6cVar.c && this.b.equals(c6cVar.b) && Arrays.equals(this.d, c6cVar.d) && Arrays.equals(this.e, c6cVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
