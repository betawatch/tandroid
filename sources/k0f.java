// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k0f {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final a0f b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = lbf.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public k0f(a0f a0fVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = a0fVar.a;
        this.a = i2;
        boolean z2 = false;
        wyh.f(i2 == iArr.length && i2 == zArr.length);
        this.b = a0fVar;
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
        if (obj == null || k0f.class != obj.getClass()) {
            return false;
        }
        k0f k0fVar = (k0f) obj;
        return this.c == k0fVar.c && this.b.equals(k0fVar.b) && Arrays.equals(this.d, k0fVar.d) && Arrays.equals(this.e, k0fVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
