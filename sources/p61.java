// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class p61 implements Iterable, Serializable {
    public static final p61 c = new p61(ht5.b);
    public static final o61 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = fl.a() ? new kci((byte) 15) : new hjh((byte) 15);
    }

    public p61(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int g(int i, int i2, int i3) {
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

    public static p61 h(int i, int i2, byte[] bArr) {
        g(i, i + i2, bArr.length);
        return new p61(d.b(i, i2, bArr));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof p61) && size() == ((p61) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof p61)) {
                return obj.equals(this);
            }
            p61 p61Var = (p61) obj;
            int i = this.a;
            int i2 = p61Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > p61Var.size()) {
                    tag.c(size, size());
                    return false;
                }
                if (size > p61Var.size()) {
                    tag.h(p61Var.size(), dja.m(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = p61Var.b;
                int l = l() + size;
                int l2 = l();
                int l3 = p61Var.l();
                while (l2 < l) {
                    if (this.b[l2] == bArr[l3]) {
                        l2++;
                        l3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int l = l();
        int i2 = size;
        for (int i3 = l; i3 < l + size; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new m61(this);
    }

    public void k(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public int l() {
        return 0;
    }

    public byte m(int i) {
        return this.b[i];
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = vdi.a(this);
        } else {
            int g = g(0, 47, size());
            concat = vdi.a(g == 0 ? c : new n61(this.b, l(), g)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return b50.k(sb, concat, "\">");
    }
}
