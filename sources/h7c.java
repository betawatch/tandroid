// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class h7c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final w6c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = jhc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public h7c(w6c w6cVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = w6cVar.a;
        this.a = i2;
        boolean z2 = false;
        x1f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = w6cVar;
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
        if (obj == null || h7c.class != obj.getClass()) {
            return false;
        }
        h7c h7cVar = (h7c) obj;
        return this.c == h7cVar.c && this.b.equals(h7cVar.b) && Arrays.equals(this.d, h7cVar.d) && Arrays.equals(this.e, h7cVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
