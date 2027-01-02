// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class e8h implements Iterable, Serializable {
    public static final e8h c = new e8h(mgh.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = k5h.a;
    }

    public e8h(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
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

    public static e8h l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new e8h(bArr2);
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof e8h) && h() == ((e8h) obj).h()) {
            if (h() == 0) {
                return true;
            }
            if (!(obj instanceof e8h)) {
                return obj.equals(this);
            }
            e8h e8hVar = (e8h) obj;
            int i = this.a;
            int i2 = e8hVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int h = h();
                if (h > e8hVar.h()) {
                    tag.c(h, h());
                    return false;
                }
                if (h > e8hVar.h()) {
                    ld6.l(b50.h(h, e8hVar.h(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = e8hVar.b;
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
        return new m61(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h = h();
        if (h() <= 50) {
            concat = zli.a(this);
        } else {
            int k = k(0, 47, h());
            concat = zli.a(k == 0 ? c : new j7h(k, this.b)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return b50.k(sb, concat, "\">");
    }
}
