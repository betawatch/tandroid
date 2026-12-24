// default package

import java.io.Serializable;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class jwd implements Serializable, Iterable {
    public static final jwd c = new jwd(k2e.b);
    public static final wvd d;
    public int a = 0;
    public final byte[] b;

    static {
        d = ptd.a() ? new und() : new mvd();
    }

    public jwd(byte[] bArr) {
        this.b = bArr;
    }

    public static jwd i(int i, int i2, byte[] bArr) {
        return new jwd(d.c(i, i2, bArr));
    }

    public final int c() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jwd) || size() != ((jwd) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof jwd)) {
            return obj.equals(this);
        }
        jwd jwdVar = (jwd) obj;
        int i = this.a;
        int i2 = jwdVar.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > jwdVar.size()) {
            int size2 = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(size);
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (size > jwdVar.size()) {
            int size3 = jwdVar.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(size);
            sb2.append(", ");
            sb2.append(size3);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = jwdVar.b;
        int c2 = c() + size;
        int c3 = c();
        int c4 = jwdVar.c();
        while (c3 < c2) {
            if (this.b[c3] != bArr[c4]) {
                return false;
            }
            c3++;
            c4++;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int c2 = c();
        int i2 = size;
        for (int i3 = c2; i3 < c2 + size; i3++) {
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
        return new t61(this);
    }

    public final byte j(int i) {
        return this.b[i];
    }

    public final int size() {
        return this.b.length;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
