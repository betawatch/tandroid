// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ptf implements Iterable, Serializable {
    public static final ptf c = new ptf(wuf.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = ftf.a;
    }

    public ptf(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        wu3.g(qs9.j(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ptf) && j() == ((ptf) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof ptf)) {
                return obj.equals(this);
            }
            ptf ptfVar = (ptf) obj;
            int i = this.a;
            int i2 = ptfVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > ptfVar.j()) {
                    qqf.a(j, j());
                    return false;
                }
                if (j > ptfVar.j()) {
                    hi6.j(o40.i(j, ptfVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = ptfVar.b;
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
        Charset charset = wuf.a;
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
            concat = bmf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            ltf ltfVar = new ltf(bArr);
            k(bArr.length);
            concat = bmf.a(ltfVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return o40.l(sb, concat, "\">");
    }
}
