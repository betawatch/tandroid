// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class n61 implements Iterable, Serializable {
    public static final n61 c = new n61(kt5.b);
    public static final m61 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = xk.a() ? new dmf((byte) 14) : new odf((byte) 14);
    }

    public n61(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int i(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            et3.g(te4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            et3.g(b10.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        et3.g(b10.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static n61 j(int i, int i2, byte[] bArr) {
        i(i, i + i2, bArr.length);
        return new n61(d.g(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof n61) && size() == ((n61) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof n61)) {
                return obj.equals(this);
            }
            n61 n61Var = (n61) obj;
            int i = this.a;
            int i2 = n61Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > n61Var.size()) {
                    w3d.c(size, size());
                    return false;
                }
                if (size > n61Var.size()) {
                    w3d.h(n61Var.size(), mk9.m(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = n61Var.b;
                int l = l() + size;
                int l2 = l();
                int l3 = n61Var.l();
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

    public byte h(int i) {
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
        return new k61(this);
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
            concat = i3f.a(this);
        } else {
            int i = i(0, 47, size());
            concat = i3f.a(i == 0 ? c : new l61(this.b, l(), i)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return b10.k(sb, concat, "\">");
    }
}
