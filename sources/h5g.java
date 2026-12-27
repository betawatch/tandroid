// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class h5g implements Iterable, Serializable {
    public static final h5g c = new h5g(odg.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = m2g.a;
    }

    public h5g(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            av3.f(jl4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            av3.f(w50.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        av3.f(w50.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static h5g l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new h5g(bArr2);
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof h5g) && h() == ((h5g) obj).h()) {
            if (h() == 0) {
                return true;
            }
            if (!(obj instanceof h5g)) {
                return obj.equals(this);
            }
            h5g h5gVar = (h5g) obj;
            int i = this.a;
            int i2 = h5gVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int h = h();
                if (h > h5gVar.h()) {
                    j9f.b(h, h());
                    return false;
                }
                if (h > h5gVar.h()) {
                    no6.j(w50.h(h, h5gVar.h(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = h5gVar.b;
                int i3 = 0;
                int i4 = 0;
                while (i3 < h) {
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

    public byte g(int i) {
        return this.b[i];
    }

    public int h() {
        return this.b.length;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int h = h();
        int i2 = h;
        for (int i3 = 0; i3 < h; i3++) {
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
        return new g81(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h = h();
        if (h() <= 50) {
            concat = peh.a(this);
        } else {
            int k = k(0, 47, h());
            concat = peh.a(k == 0 ? c : new m4g(k, this.b)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return w50.k(sb, concat, "\">");
    }
}
