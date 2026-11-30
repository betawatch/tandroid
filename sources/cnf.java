// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class cnf implements Iterable, Serializable {
    public static final cnf c = new cnf(jof.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = smf.a;
    }

    public cnf(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        js3.g(jl9.j(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof cnf) && j() == ((cnf) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof cnf)) {
                return obj.equals(this);
            }
            cnf cnfVar = (cnf) obj;
            int i = this.a;
            int i2 = cnfVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > cnfVar.j()) {
                    p4d.c(j, j());
                    return false;
                }
                if (j > cnfVar.j()) {
                    wd6.i(b00.h(j, cnfVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = cnfVar.b;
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
        Charset charset = jof.a;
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
            concat = aff.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            ymf ymfVar = new ymf(bArr);
            k(bArr.length);
            concat = aff.a(ymfVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return b00.k(sb, concat, "\">");
    }
}
