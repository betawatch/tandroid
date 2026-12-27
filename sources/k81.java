// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class k81 implements Iterable, Serializable {
    public static final k81 c = new k81(d46.b);
    public static final j81 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = ql.a() ? new ju7() : new sr5();
    }

    public k81(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            bv3.d(kl4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            bv3.d(w50.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        bv3.d(w50.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static k81 h(int i, int i2, byte[] bArr) {
        g(i, i + i2, bArr.length);
        return new k81(d.e(i, i2, bArr));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof k81) && size() == ((k81) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof k81)) {
                return obj.equals(this);
            }
            k81 k81Var = (k81) obj;
            int i = this.a;
            int i2 = k81Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > k81Var.size()) {
                    yaf.b(size, size());
                    return false;
                }
                if (size > k81Var.size()) {
                    yaf.g(k81Var.size(), ayb.l(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = k81Var.b;
                int l = l() + size;
                int l2 = l();
                int l3 = k81Var.l();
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
        return new h81(this);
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
            concat = z8h.a(this);
        } else {
            int g = g(0, 47, size());
            concat = z8h.a(g == 0 ? c : new i81(this.b, l(), g)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return w50.k(sb, concat, "\">");
    }
}
