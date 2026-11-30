// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class klf implements Iterable, Serializable {
    public static final klf c = new klf(rmf.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = alf.a;
    }

    public klf(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        bv3.g(ck9.k(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof klf) && j() == ((klf) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof klf)) {
                return obj.equals(this);
            }
            klf klfVar = (klf) obj;
            int i = this.a;
            int i2 = klfVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > klfVar.j()) {
                    m6d.b(j, j());
                    return false;
                }
                if (j > klfVar.j()) {
                    kr5.i(b00.h(j, klfVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = klfVar.b;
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
        Charset charset = rmf.a;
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
            concat = zcf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            glf glfVar = new glf(bArr);
            k(bArr.length);
            concat = zcf.a(glfVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return b00.k(sb, concat, "\">");
    }
}
