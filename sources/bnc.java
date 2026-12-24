// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bnc {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final rmc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ayc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public bnc(rmc rmcVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = rmcVar.a;
        this.a = i2;
        boolean z2 = false;
        alf.f(i2 == iArr.length && i2 == zArr.length);
        this.b = rmcVar;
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
        if (obj == null || bnc.class != obj.getClass()) {
            return false;
        }
        bnc bncVar = (bnc) obj;
        return this.c == bncVar.c && this.b.equals(bncVar.b) && Arrays.equals(this.d, bncVar.d) && Arrays.equals(this.e, bncVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
