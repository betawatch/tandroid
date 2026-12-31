// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class l8h implements Iterable, Serializable {
    public static final l8h c = new l8h(tgh.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = r5h.a;
    }

    public l8h(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            lq3.d(of4.q(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            lq3.d(c50.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        lq3.d(c50.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static l8h l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new l8h(bArr2);
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof l8h) && h() == ((l8h) obj).h()) {
            if (h() == 0) {
                return true;
            }
            if (!(obj instanceof l8h)) {
                return obj.equals(this);
            }
            l8h l8hVar = (l8h) obj;
            int i = this.a;
            int i2 = l8hVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int h = h();
                if (h > l8hVar.h()) {
                    scg.b(h, h());
                    return false;
                }
                if (h > l8hVar.h()) {
                    qf6.j(c50.h(h, l8hVar.h(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = l8hVar.b;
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
        return new s61(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h = h();
        if (h() <= 50) {
            concat = bli.a(this);
        } else {
            int k = k(0, 47, h());
            concat = bli.a(k == 0 ? c : new q7h(k, this.b)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return c50.k(sb, concat, "\">");
    }
}
