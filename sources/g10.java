// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g10 {
    public static final g10 d;
    public final int a;
    public final int b;
    public final g06 c;

    static {
        g10 g10Var;
        if (Build.VERSION.SDK_INT >= 33) {
            f06 f06Var = new f06(4);
            for (int i = 1; i <= 10; i++) {
                f06Var.c(Integer.valueOf(ovc.v(i)));
            }
            g10Var = new g10(2, f06Var.h());
        } else {
            g10Var = new g10(2, 10);
        }
        d = g10Var;
    }

    public g10(int i, Set set) {
        this.a = i;
        g06 q = g06.q(set);
        this.c = q;
        xsc it = q.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 = Math.max(i2, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g10)) {
            return false;
        }
        g10 g10Var = (g10) obj;
        return this.a == g10Var.a && this.b == g10Var.b && Objects.equals(this.c, g10Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        g06 g06Var = this.c;
        return i + (g06Var == null ? 0 : g06Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public g10(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
