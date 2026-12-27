// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class mug implements Serializable, Iterable {
    public static final mug c = new mug(a0h.b);
    public static final itg d;
    public int a = 0;
    public final byte[] b;

    static {
        d = dqg.a() ? new q7f((byte) 4) : new kve();
    }

    public mug(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static mug h(int i, int i2, byte[] bArr) {
        l(i, i + i2, bArr.length);
        return new mug(d.a(i, i2, bArr));
    }

    public static int l(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mug) || g() != ((mug) obj).g()) {
            return false;
        }
        if (g() == 0) {
            return true;
        }
        if (!(obj instanceof mug)) {
            return obj.equals(this);
        }
        mug mugVar = (mug) obj;
        int i = this.a;
        int i2 = mugVar.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int g = g();
        if (g > mugVar.g()) {
            int g2 = g();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(g);
            sb.append(g2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (g > mugVar.g()) {
            int g3 = mugVar.g();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(g);
            sb2.append(", ");
            sb2.append(g3);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = mugVar.b;
        int m = m() + g;
        int m2 = m();
        int m3 = mugVar.m();
        while (m2 < m) {
            if (this.b[m2] != bArr[m3]) {
                return false;
            }
            m2++;
            m3++;
        }
        return true;
    }

    public int g() {
        return this.b.length;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int g = g();
        int m = m();
        int i2 = g;
        for (int i3 = m; i3 < m + g; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new h81(this);
    }

    public byte k(int i) {
        return this.b[i];
    }

    public int m() {
        return 0;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int g = g();
        if (g() <= 50) {
            concat = yhh.a(this);
        } else {
            int l = l(0, 47, g());
            concat = yhh.a(l == 0 ? c : new tsg(this.b, m(), l)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(g);
        sb.append(" contents=\"");
        return w50.k(sb, concat, "\">");
    }
}
