// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class q71 implements Iterable, Serializable {
    public static final q71 c = new q71(e36.b);
    public static final p71 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = sk.a() ? new bt7() : new uq5();
    }

    public q71(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            au3.e(nk4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            au3.e(y40.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        au3.e(y40.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static q71 j(int i, int i2, byte[] bArr) {
        g(i, i + i2, bArr.length);
        return new q71(d.e(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof q71) && size() == ((q71) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof q71)) {
                return obj.equals(this);
            }
            q71 q71Var = (q71) obj;
            int i = this.a;
            int i2 = q71Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > q71Var.size()) {
                    hpd.b(size, size());
                    return false;
                }
                if (size > q71Var.size()) {
                    ild.b(q71Var.size(), le9.m(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = q71Var.b;
                int l = l() + size;
                int l2 = l();
                int l3 = q71Var.l();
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

    public byte f(int i) {
        return this.b[i];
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
        return new n71(this);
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
            concat = vmf.a(this);
        } else {
            int g = g(0, 47, size());
            concat = vmf.a(g == 0 ? c : new o71(this.b, l(), g)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return y40.k(sb, concat, "\">");
    }
}
