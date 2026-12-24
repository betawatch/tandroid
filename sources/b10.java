// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class b10 {
    public static final b10 d;
    public final int a;
    public final int b;
    public final xv5 c;

    static {
        b10 b10Var;
        if (Build.VERSION.SDK_INT >= 33) {
            wv5 wv5Var = new wv5(4);
            for (int i = 1; i <= 10; i++) {
                wv5Var.c(Integer.valueOf(spc.t(i)));
            }
            b10Var = new b10(2, wv5Var.g());
        } else {
            b10Var = new b10(2, 10);
        }
        d = b10Var;
    }

    public b10(int i, Set set) {
        this.a = i;
        xv5 q = xv5.q(set);
        this.c = q;
        xmc it = q.iterator();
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
        if (!(obj instanceof b10)) {
            return false;
        }
        b10 b10Var = (b10) obj;
        return this.a == b10Var.a && this.b == b10Var.b && Objects.equals(this.c, b10Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        xv5 xv5Var = this.c;
        return i + (xv5Var == null ? 0 : xv5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public b10(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
