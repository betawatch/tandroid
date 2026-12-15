// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dcc {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final sbc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = gmc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public dcc(sbc sbcVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = sbcVar.a;
        this.a = i2;
        boolean z2 = false;
        a7f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = sbcVar;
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
        if (obj == null || dcc.class != obj.getClass()) {
            return false;
        }
        dcc dccVar = (dcc) obj;
        return this.c == dccVar.c && this.b.equals(dccVar.b) && Arrays.equals(this.d, dccVar.d) && Arrays.equals(this.e, dccVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
