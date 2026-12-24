// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cfc {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final sec b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = spc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public cfc(sec secVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = secVar.a;
        this.a = i2;
        boolean z2 = false;
        uaf.f(i2 == iArr.length && i2 == zArr.length);
        this.b = secVar;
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
        if (obj == null || cfc.class != obj.getClass()) {
            return false;
        }
        cfc cfcVar = (cfc) obj;
        return this.c == cfcVar.c && this.b.equals(cfcVar.b) && Arrays.equals(this.d, cfcVar.d) && Arrays.equals(this.e, cfcVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
