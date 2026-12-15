// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mcc {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final bcc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = pmc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public mcc(bcc bccVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = bccVar.a;
        this.a = i2;
        boolean z2 = false;
        m7f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = bccVar;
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
        if (obj == null || mcc.class != obj.getClass()) {
            return false;
        }
        mcc mccVar = (mcc) obj;
        return this.c == mccVar.c && this.b.equals(mccVar.b) && Arrays.equals(this.d, mccVar.d) && Arrays.equals(this.e, mccVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
