// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kcc {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final zbc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = nmc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public kcc(zbc zbcVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = zbcVar.a;
        this.a = i2;
        boolean z2 = false;
        k7f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = zbcVar;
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
        if (obj == null || kcc.class != obj.getClass()) {
            return false;
        }
        kcc kccVar = (kcc) obj;
        return this.c == kccVar.c && this.b.equals(kccVar.b) && Arrays.equals(this.d, kccVar.d) && Arrays.equals(this.e, kccVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
