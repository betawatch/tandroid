// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class j6g implements Iterable, Serializable {
    public static final j6g c = new j6g(q7g.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = z5g.a;
    }

    public j6g(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        hv3.e(dg9.m(i, "End index: 47 >= "));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof j6g) && h() == ((j6g) obj).h()) {
            if (h() == 0) {
                return true;
            }
            if (!(obj instanceof j6g)) {
                return obj.equals(this);
            }
            j6g j6gVar = (j6g) obj;
            int i = this.a;
            int i2 = j6gVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int h = h();
                if (h > j6gVar.h()) {
                    uod.c(h, h());
                    return false;
                }
                if (h > j6gVar.h()) {
                    wo6.j(y50.h(h, j6gVar.h(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = j6gVar.b;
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
        Charset charset = q7g.a;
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
        return new n81(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h = h();
        if (h() <= 50) {
            concat = hzf.a(this);
        } else {
            k(h());
            byte[] bArr = this.b;
            f6g f6gVar = new f6g(bArr);
            k(bArr.length);
            concat = hzf.a(f6gVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return y50.k(sb, concat, "\">");
    }
}
