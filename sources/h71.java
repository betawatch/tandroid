// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class h71 implements Iterable, Serializable {
    public static final h71 c = new h71(qy5.b);
    public static final g71 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = dl.a() ? new d5i((byte) 15) : new ach();
    }

    public h71(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            bs3.d(sh4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            bs3.d(h50.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        bs3.d(h50.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static h71 h(int i, int i2, byte[] bArr) {
        g(i, i + i2, bArr.length);
        return new h71(d.d(i, i2, bArr));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof h71) && size() == ((h71) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof h71)) {
                return obj.equals(this);
            }
            h71 h71Var = (h71) obj;
            int i = this.a;
            int i2 = h71Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > h71Var.size()) {
                    i3g.c(size, size());
                    return false;
                }
                if (size > h71Var.size()) {
                    i3g.h(h71Var.size(), mob.m(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = h71Var.b;
                int l = l() + size;
                int l2 = l();
                int l3 = h71Var.l();
                while (l2 < l) {
                    if (this.b[l2] == bArr[l3]) {
                        l2++;
                        l3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int l = l();
        int i2 = size;
        for (int i3 = l; i3 < l + size; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e71(this);
    }

    public void k(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public int l() {
        return 0;
    }

    public byte m(int i) {
        return this.b[i];
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = r3i.a(this);
        } else {
            int g = g(0, 47, size());
            concat = r3i.a(g == 0 ? c : new f71(this.b, l(), g)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return h50.k(sb, concat, "\">");
    }
}
