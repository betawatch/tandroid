// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s8f {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final i8f b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = pjf.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public s8f(i8f i8fVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = i8fVar.a;
        this.a = i2;
        boolean z2 = false;
        a7i.f(i2 == iArr.length && i2 == zArr.length);
        this.b = i8fVar;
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
        if (obj == null || s8f.class != obj.getClass()) {
            return false;
        }
        s8f s8fVar = (s8f) obj;
        return this.c == s8fVar.c && this.b.equals(s8fVar.b) && Arrays.equals(this.d, s8fVar.d) && Arrays.equals(this.e, s8fVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
