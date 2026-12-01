// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class fof implements Iterable, Serializable {
    public static final fof c = new fof(mpf.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = vnf.a;
    }

    public fof(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        dt3.g(nm9.j(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof fof) && j() == ((fof) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof fof)) {
                return obj.equals(this);
            }
            fof fofVar = (fof) obj;
            int i = this.a;
            int i2 = fofVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > fofVar.j()) {
                    u5d.c(j, j());
                    return false;
                }
                if (j > fofVar.j()) {
                    te6.i(m00.h(j, fofVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = fofVar.b;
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
        Charset charset = mpf.a;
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
        return new w51(this);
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
            concat = igf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            bof bofVar = new bof(bArr);
            k(bArr.length);
            concat = igf.a(bofVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return m00.k(sb, concat, "\">");
    }
}
