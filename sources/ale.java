// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ale implements Iterable, Serializable {
    public static final ale c = new ale(ite.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = fie.a;
    }

    public ale(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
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

    public static ale l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new ale(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ale) && j() == ((ale) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof ale)) {
                return obj.equals(this);
            }
            ale aleVar = (ale) obj;
            int i = this.a;
            int i2 = aleVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > aleVar.j()) {
                    hpd.b(j, j());
                    return false;
                }
                if (j > aleVar.j()) {
                    nn6.k(y40.h(j, aleVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = aleVar.b;
                int i3 = 0;
                int i4 = 0;
                while (i3 < j) {
                    if (this.b[i3] == bArr[i4]) {
                        i3++;
                        i4++;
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

    public byte g(int i) {
        return this.b[i];
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int j = j();
        int i2 = j;
        for (int i3 = 0; i3 < j; i3++) {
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

    public int j() {
        return this.b.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int j = j();
        if (j() <= 50) {
            concat = vtf.a(this);
        } else {
            int k = k(0, 47, j());
            concat = vtf.a(k == 0 ? c : new eke(k, this.b)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return y40.k(sb, concat, "\">");
    }
}
