// default package

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class loe implements Iterable, Serializable {
    public static final loe c = new loe(uqe.a);
    public int a = 0;
    public final byte[] b;

    static {
        int i = wme.a;
    }

    public loe(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int n(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            hu3.g(bh4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            hu3.g(k10.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        hu3.g(k10.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static loe o(int i, byte[] bArr) {
        n(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return new loe(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof loe) && k() == ((loe) obj).k()) {
            if (k() == 0) {
                return true;
            }
            if (!(obj instanceof loe)) {
                return obj.equals(this);
            }
            loe loeVar = (loe) obj;
            int i = this.a;
            int i2 = loeVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int k = k();
                if (k > loeVar.k()) {
                    c9d.c(k, k());
                    return false;
                }
                if (k > loeVar.k()) {
                    jh6.j(k10.h(k, loeVar.k(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = loeVar.b;
                int j = j() + k;
                int j2 = j();
                int j3 = loeVar.j();
                while (j2 < j) {
                    if (this.b[j2] == bArr[j3]) {
                        j2++;
                        j3++;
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
        int k = k();
        int j = j();
        byte[] bArr = uqe.a;
        int i2 = k;
        for (int i3 = j; i3 < j + k; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    public byte i(int i) {
        return this.b[i];
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new t61(this);
    }

    public int j() {
        return 0;
    }

    public int k() {
        return this.b.length;
    }

    public void l(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public final ByteArrayInputStream m() {
        return new ByteArrayInputStream(this.b, j(), k());
    }

    public final byte[] p() {
        int k = k();
        if (k == 0) {
            return uqe.a;
        }
        byte[] bArr = new byte[k];
        l(k, bArr);
        return bArr;
    }

    public final String toString() {
        loe uneVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int k = k();
        if (k() <= 50) {
            concat = kgf.a(this);
        } else {
            int n = n(0, 47, k());
            if (n == 0) {
                uneVar = c;
            } else {
                uneVar = new une(this.b, j(), n);
            }
            concat = kgf.a(uneVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(k);
        sb.append(" contents=\"");
        return k10.k(sb, concat, "\">");
    }
}
