// default package

import java.io.Serializable;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class g3e implements Serializable, Iterable {
    public static final g3e c = new g3e(g9e.b);
    public static final t2e d;
    public int a = 0;
    public final byte[] b;

    static {
        d = p0e.a() ? new avd() : new qtd();
    }

    public g3e(byte[] bArr) {
        this.b = bArr;
    }

    public static g3e g(int i, int i2, byte[] bArr) {
        return new g3e(d.c(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g3e) || size() != ((g3e) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof g3e)) {
            return obj.equals(this);
        }
        g3e g3eVar = (g3e) obj;
        int i = this.a;
        int i2 = g3eVar.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > g3eVar.size()) {
            int size2 = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(size);
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (size > g3eVar.size()) {
            int size3 = g3eVar.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(size);
            sb2.append(", ");
            sb2.append(size3);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = g3eVar.b;
        int f = f() + size;
        int f2 = f();
        int f3 = g3eVar.f();
        while (f2 < f) {
            if (this.b[f2] != bArr[f3]) {
                return false;
            }
            f2++;
            f3++;
        }
        return true;
    }

    public final int f() {
        return 0;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int f = f();
        int i2 = size;
        for (int i3 = f; i3 < f + size; i3++) {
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
        return new n71(this);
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
