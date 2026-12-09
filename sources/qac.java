// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qac {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final fac b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = wkc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public qac(fac facVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = facVar.a;
        this.a = i2;
        boolean z2 = false;
        p5f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = facVar;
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
        if (obj == null || qac.class != obj.getClass()) {
            return false;
        }
        qac qacVar = (qac) obj;
        return this.c == qacVar.c && this.b.equals(qacVar.b) && Arrays.equals(this.d, qacVar.d) && Arrays.equals(this.e, qacVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
