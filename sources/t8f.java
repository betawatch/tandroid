// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class t8f implements Serializable, Iterable {
    public static final t8f c = new t8f(hef.b);
    public static final p7f d;
    public int a = 0;
    public final byte[] b;

    static {
        d = k4f.a() ? new wld((byte) 4) : new r9d();
    }

    public t8f(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static t8f j(int i, int i2, byte[] bArr) {
        l(i, i + i2, bArr.length);
        return new t8f(d.a(i, i2, bArr));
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

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t8f) || g() != ((t8f) obj).g()) {
            return false;
        }
        if (g() == 0) {
            return true;
        }
        if (!(obj instanceof t8f)) {
            return obj.equals(this);
        }
        t8f t8fVar = (t8f) obj;
        int i = this.a;
        int i2 = t8fVar.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int g = g();
        if (g > t8fVar.g()) {
            int g2 = g();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(g);
            sb.append(g2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (g > t8fVar.g()) {
            int g3 = t8fVar.g();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(g);
            sb2.append(", ");
            sb2.append(g3);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = t8fVar.b;
        int m = m() + g;
        int m2 = m();
        int m3 = t8fVar.m();
        while (m2 < m) {
            if (this.b[m2] != bArr[m3]) {
                return false;
            }
            m2++;
            m3++;
        }
        return true;
    }

    public byte f(int i) {
        return this.b[i];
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
        return new n71(this);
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
            concat = vvf.a(this);
        } else {
            int l = l(0, 47, g());
            concat = vvf.a(l == 0 ? c : new a7f(this.b, m(), l)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(g);
        sb.append(" contents=\"");
        return y40.k(sb, concat, "\">");
    }
}
