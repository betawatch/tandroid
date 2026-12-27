// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f6e {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final v5e b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ghe.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public f6e(v5e v5eVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = v5eVar.a;
        this.a = i2;
        boolean z2 = false;
        i4h.f(i2 == iArr.length && i2 == zArr.length);
        this.b = v5eVar;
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
        if (obj == null || f6e.class != obj.getClass()) {
            return false;
        }
        f6e f6eVar = (f6e) obj;
        return this.c == f6eVar.c && this.b.equals(f6eVar.b) && Arrays.equals(this.d, f6eVar.d) && Arrays.equals(this.e, f6eVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
