// default package

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class die implements Iterable, Serializable {
    public static final die c = new die(nke.a);
    public int a = 0;
    public final byte[] b;

    static {
        int i = oge.a;
    }

    public die(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int n(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            bv3.g(me4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            bv3.g(b00.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        bv3.g(b00.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static die o(int i, byte[] bArr) {
        n(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return new die(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof die) && k() == ((die) obj).k()) {
            if (k() == 0) {
                return true;
            }
            if (!(obj instanceof die)) {
                return obj.equals(this);
            }
            die dieVar = (die) obj;
            int i = this.a;
            int i2 = dieVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int k = k();
                if (k > dieVar.k()) {
                    m6d.b(k, k());
                    return false;
                }
                if (k > dieVar.k()) {
                    kr5.i(b00.h(k, dieVar.k(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = dieVar.b;
                int j = j() + k;
                int j2 = j();
                int j3 = dieVar.j();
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
        byte[] bArr = nke.a;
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
        return new l51(this);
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
            return nke.a;
        }
        byte[] bArr = new byte[k];
        l(k, bArr);
        return bArr;
    }

    public final String toString() {
        die mheVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int k = k();
        if (k() <= 50) {
            concat = u9f.a(this);
        } else {
            int n = n(0, 47, k());
            if (n == 0) {
                mheVar = c;
            } else {
                mheVar = new mhe(this.b, j(), n);
            }
            concat = u9f.a(mheVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(k);
        sb.append(" contents=\"");
        return b00.k(sb, concat, "\">");
    }
}
