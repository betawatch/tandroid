// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class j7c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final y6c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = mhc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public j7c(y6c y6cVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = y6cVar.a;
        this.a = i2;
        boolean z2 = false;
        y1f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = y6cVar;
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
        if (obj == null || j7c.class != obj.getClass()) {
            return false;
        }
        j7c j7cVar = (j7c) obj;
        return this.c == j7cVar.c && this.b.equals(j7cVar.b) && Arrays.equals(this.d, j7cVar.d) && Arrays.equals(this.e, j7cVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
