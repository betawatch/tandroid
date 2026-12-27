// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t4e {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final i4e b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ufe.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public t4e(i4e i4eVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = i4eVar.a;
        this.a = i2;
        boolean z2 = false;
        v2h.f(i2 == iArr.length && i2 == zArr.length);
        this.b = i4eVar;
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
        if (obj == null || t4e.class != obj.getClass()) {
            return false;
        }
        t4e t4eVar = (t4e) obj;
        return this.c == t4eVar.c && this.b.equals(t4eVar.b) && Arrays.equals(this.d, t4eVar.d) && Arrays.equals(this.e, t4eVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
