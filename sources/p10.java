// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p10 {
    public static final p10 d;
    public final int a;
    public final int b;
    public final pv5 c;

    static {
        p10 p10Var;
        if (Build.VERSION.SDK_INT >= 33) {
            ov5 ov5Var = new ov5(4);
            for (int i = 1; i <= 10; i++) {
                ov5Var.c(Integer.valueOf(t7f.v(i)));
            }
            p10Var = new p10(2, ov5Var.h());
        } else {
            p10Var = new p10(2, 10);
        }
        d = p10Var;
    }

    public p10(int i, Set set) {
        this.a = i;
        pv5 q = pv5.q(set);
        this.c = q;
        b5f it = q.iterator();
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
        if (!(obj instanceof p10)) {
            return false;
        }
        p10 p10Var = (p10) obj;
        return this.a == p10Var.a && this.b == p10Var.b && Objects.equals(this.c, p10Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        pv5 pv5Var = this.c;
        return i + (pv5Var == null ? 0 : pv5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public p10(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
