// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hxe {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final wwe b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = t7f.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public hxe(wwe wweVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = wweVar.a;
        this.a = i2;
        boolean z2 = false;
        evh.f(i2 == iArr.length && i2 == zArr.length);
        this.b = wweVar;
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
        if (obj == null || hxe.class != obj.getClass()) {
            return false;
        }
        hxe hxeVar = (hxe) obj;
        return this.c == hxeVar.c && this.b.equals(hxeVar.b) && Arrays.equals(this.d, hxeVar.d) && Arrays.equals(this.e, hxeVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
