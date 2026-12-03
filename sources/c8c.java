// default package

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class c8c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final r7c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = hic.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public c8c(r7c r7cVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = r7cVar.a;
        this.a = i2;
        boolean z2 = false;
        v2f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = r7cVar;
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
        if (obj == null || c8c.class != obj.getClass()) {
            return false;
        }
        c8c c8cVar = (c8c) obj;
        return this.c == c8cVar.c && this.b.equals(c8cVar.b) && Arrays.equals(this.d, c8cVar.d) && Arrays.equals(this.e, c8cVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
