// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f5c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final u4c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ifc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public f5c(u4c u4cVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = u4cVar.a;
        this.a = i2;
        boolean z2 = false;
        kze.f(i2 == iArr.length && i2 == zArr.length);
        this.b = u4cVar;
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
        if (obj == null || f5c.class != obj.getClass()) {
            return false;
        }
        f5c f5cVar = (f5c) obj;
        return this.c == f5cVar.c && this.b.equals(f5cVar.b) && Arrays.equals(this.d, f5cVar.d) && Arrays.equals(this.e, f5cVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
