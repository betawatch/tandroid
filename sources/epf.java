// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class epf implements Iterable, Serializable {
    public static final epf c = new epf(lqf.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = uof.a;
    }

    public epf(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        yt3.g(ep9.j(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof epf) && j() == ((epf) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof epf)) {
                return obj.equals(this);
            }
            epf epfVar = (epf) obj;
            int i = this.a;
            int i2 = epfVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > epfVar.j()) {
                    h7d.c(j, j());
                    return false;
                }
                if (j > epfVar.j()) {
                    pf6.i(a10.h(j, epfVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = epfVar.b;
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
        Charset charset = lqf.a;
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
        return new j61(this);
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
            concat = hhf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            apf apfVar = new apf(bArr);
            k(bArr.length);
            concat = hhf.a(apfVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return a10.k(sb, concat, "\">");
    }
}
