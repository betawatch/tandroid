// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class b8c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final q7c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = gic.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public b8c(q7c q7cVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = q7cVar.a;
        this.a = i2;
        boolean z2 = false;
        v2f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = q7cVar;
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
        if (obj == null || b8c.class != obj.getClass()) {
            return false;
        }
        b8c b8cVar = (b8c) obj;
        return this.c == b8cVar.c && this.b.equals(b8cVar.b) && Arrays.equals(this.d, b8cVar.d) && Arrays.equals(this.e, b8cVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
