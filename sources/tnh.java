// default package

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class tnh implements Iterable, Serializable {
    public static final tnh c = new tnh(bqh.a);
    public int a = 0;
    public final byte[] b;

    static {
        int i = emh.a;
    }

    public tnh(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int n(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            cp3.d(vd4.q(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            cp3.d(b50.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        cp3.d(b50.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static tnh o(int i, byte[] bArr) {
        n(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return new tnh(bArr2);
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof tnh) && k() == ((tnh) obj).k()) {
            if (k() == 0) {
                return true;
            }
            if (!(obj instanceof tnh)) {
                return obj.equals(this);
            }
            tnh tnhVar = (tnh) obj;
            int i = this.a;
            int i2 = tnhVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int k = k();
                if (k > tnhVar.k()) {
                    tag.c(k, k());
                    return false;
                }
                if (k > tnhVar.k()) {
                    ld6.l(b50.h(k, tnhVar.k(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = tnhVar.b;
                int h = h() + k;
                int h2 = h();
                int h3 = tnhVar.h();
                while (h2 < h) {
                    if (this.b[h2] == bArr[h3]) {
                        h2++;
                        h3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public byte g(int i) {
        return this.b[i];
    }

    public int h() {
        return 0;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int k = k();
        int h = h();
        byte[] bArr = bqh.a;
        int i2 = k;
        for (int i3 = h; i3 < h + k; i3++) {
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
        return new m61(this);
    }

    public int k() {
        return this.b.length;
    }

    public void l(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public final ByteArrayInputStream m() {
        return new ByteArrayInputStream(this.b, h(), k());
    }

    public final byte[] p() {
        int k = k();
        if (k == 0) {
            return bqh.a;
        }
        byte[] bArr = new byte[k];
        l(k, bArr);
        return bArr;
    }

    public final String toString() {
        tnh cnhVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int k = k();
        if (k() <= 50) {
            concat = yli.a(this);
        } else {
            int n = n(0, 47, k());
            if (n == 0) {
                cnhVar = c;
            } else {
                cnhVar = new cnh(this.b, h(), n);
            }
            concat = yli.a(cnhVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(k);
        sb.append(" contents=\"");
        return b50.k(sb, concat, "\">");
    }
}
