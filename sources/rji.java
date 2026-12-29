// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class rji implements Iterable, Serializable {
    public static final rji c = new rji(yki.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = hji.a;
    }

    public rji(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        bs3.d(mob.j(i, "End index: 47 >= "));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof rji) && h() == ((rji) obj).h()) {
            if (h() == 0) {
                return true;
            }
            if (!(obj instanceof rji)) {
                return obj.equals(this);
            }
            rji rjiVar = (rji) obj;
            int i = this.a;
            int i2 = rjiVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int h = h();
                if (h > rjiVar.h()) {
                    i3g.c(h, h());
                    return false;
                }
                if (h > rjiVar.h()) {
                    ej6.j(h50.h(h, rjiVar.h(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = rjiVar.b;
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
        Charset charset = yki.a;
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
        return new e71(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h = h();
        if (h() <= 50) {
            concat = rdi.a(this);
        } else {
            k(h());
            byte[] bArr = this.b;
            nji njiVar = new nji(bArr);
            k(bArr.length);
            concat = rdi.a(njiVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return h50.k(sb, concat, "\">");
    }
}
