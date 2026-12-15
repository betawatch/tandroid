// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class uae implements Iterable, Serializable {
    public static final uae c = new uae(cje.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = a8e.a;
    }

    public uae(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            wu3.g(jo4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            wu3.g(o40.i(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        wu3.g(o40.i(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static uae l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new uae(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof uae) && j() == ((uae) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof uae)) {
                return obj.equals(this);
            }
            uae uaeVar = (uae) obj;
            int i = this.a;
            int i2 = uaeVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > uaeVar.j()) {
                    sqf.a(j, j());
                    return false;
                }
                if (j > uaeVar.j()) {
                    ji6.j(o40.i(j, uaeVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = uaeVar.b;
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
        return new w61(this);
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
            concat = lif.a(this);
        } else {
            int k = k(0, 47, j());
            concat = lif.a(k == 0 ? c : new z9e(k, this.b)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return o40.l(sb, concat, "\">");
    }
}
