// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class m2e implements Iterable, Serializable {
    public static final m2e c = new m2e(uae.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = rzd.a;
    }

    public m2e(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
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

    public static m2e l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new m2e(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof m2e) && j() == ((m2e) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof m2e)) {
                return obj.equals(this);
            }
            m2e m2eVar = (m2e) obj;
            int i = this.a;
            int i2 = m2eVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > m2eVar.j()) {
                    m6d.b(j, j());
                    return false;
                }
                if (j > m2eVar.j()) {
                    kr5.i(b00.h(j, m2eVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = m2eVar.b;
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

    public byte h(int i) {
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

    public byte i(int i) {
        return this.b[i];
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new l51(this);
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
            concat = x9f.a(this);
        } else {
            int k = k(0, 47, j());
            concat = x9f.a(k == 0 ? c : new r1e(k, this.b)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return b00.k(sb, concat, "\">");
    }
}
