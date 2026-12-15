// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class occ {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final dcc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = smc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public occ(dcc dccVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = dccVar.a;
        this.a = i2;
        boolean z2 = false;
        o7f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = dccVar;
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
        if (obj == null || occ.class != obj.getClass()) {
            return false;
        }
        occ occVar = (occ) obj;
        return this.c == occVar.c && this.b.equals(occVar.b) && Arrays.equals(this.d, occVar.d) && Arrays.equals(this.e, occVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
