// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class srf implements Iterable, Serializable {
    public static final srf c = new srf(zsf.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = irf.a;
    }

    public srf(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        hu3.g(op9.k(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof srf) && j() == ((srf) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof srf)) {
                return obj.equals(this);
            }
            srf srfVar = (srf) obj;
            int i = this.a;
            int i2 = srfVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > srfVar.j()) {
                    c9d.c(j, j());
                    return false;
                }
                if (j > srfVar.j()) {
                    jh6.j(k10.h(j, srfVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = srfVar.b;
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
        Charset charset = zsf.a;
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
        return new t61(this);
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
            concat = ckf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            orf orfVar = new orf(bArr);
            k(bArr.length);
            concat = ckf.a(orfVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return k10.k(sb, concat, "\">");
    }
}
