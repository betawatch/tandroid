// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class aoh implements Iterable, Serializable {
    public static final aoh c = new aoh(iph.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = qnh.a;
    }

    public aoh(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        av3.f(uwb.i(i, "End index: 47 >= "));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof aoh) && h() == ((aoh) obj).h()) {
            if (h() == 0) {
                return true;
            }
            if (!(obj instanceof aoh)) {
                return obj.equals(this);
            }
            aoh aohVar = (aoh) obj;
            int i = this.a;
            int i2 = aohVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int h = h();
                if (h > aohVar.h()) {
                    j9f.b(h, h());
                    return false;
                }
                if (h > aohVar.h()) {
                    no6.j(w50.h(h, aohVar.h(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = aohVar.b;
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
        Charset charset = iph.a;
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
            concat = ghh.a(this);
        } else {
            k(h());
            byte[] bArr = this.b;
            wnh wnhVar = new wnh(bArr);
            k(bArr.length);
            concat = ghh.a(wnhVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return w50.k(sb, concat, "\">");
    }
}
