// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class q81 implements Iterable, Serializable {
    public static final q81 c = new q81(l46.b);
    public static final p81 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = sl.a() ? new nu7() : new bs5();
    }

    public q81(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            hv3.e(rl4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            hv3.e(y50.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        hv3.e(y50.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static q81 h(int i, int i2, byte[] bArr) {
        g(i, i + i2, bArr.length);
        return new q81(d.e(i, i2, bArr));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof q81) && size() == ((q81) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof q81)) {
                return obj.equals(this);
            }
            q81 q81Var = (q81) obj;
            int i = this.a;
            int i2 = q81Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > q81Var.size()) {
                    uod.c(size, size());
                    return false;
                }
                if (size > q81Var.size()) {
                    uod.h(q81Var.size(), xyb.k(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = q81Var.b;
                int l = l() + size;
                int l2 = l();
                int l3 = q81Var.l();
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
        return new n81(this);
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
            concat = ipf.a(this);
        } else {
            int g = g(0, 47, size());
            concat = ipf.a(g == 0 ? c : new o81(this.b, l(), g)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return y50.k(sb, concat, "\">");
    }
}
