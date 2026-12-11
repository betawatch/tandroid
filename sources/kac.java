// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kac {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final z9c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = nkc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public kac(z9c z9cVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = z9cVar.a;
        this.a = i2;
        boolean z2 = false;
        g5f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = z9cVar;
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
        if (obj == null || kac.class != obj.getClass()) {
            return false;
        }
        kac kacVar = (kac) obj;
        return this.c == kacVar.c && this.b.equals(kacVar.b) && Arrays.equals(this.d, kacVar.d) && Arrays.equals(this.e, kacVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
