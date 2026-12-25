// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class slc {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final hlc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = swc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public slc(hlc hlcVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = hlcVar.a;
        this.a = i2;
        boolean z2 = false;
        tjf.f(i2 == iArr.length && i2 == zArr.length);
        this.b = hlcVar;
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
        if (obj == null || slc.class != obj.getClass()) {
            return false;
        }
        slc slcVar = (slc) obj;
        return this.c == slcVar.c && this.b.equals(slcVar.b) && Arrays.equals(this.d, slcVar.d) && Arrays.equals(this.e, slcVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
