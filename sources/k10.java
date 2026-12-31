// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k10 {
    public static final k10 d;
    public final int a;
    public final int b;
    public final hs5 c;

    static {
        k10 k10Var;
        if (Build.VERSION.SDK_INT >= 33) {
            gs5 gs5Var = new gs5(4);
            for (int i = 1; i <= 10; i++) {
                gs5Var.f(Integer.valueOf(pjf.v(i)));
            }
            k10Var = new k10(2, gs5Var.h());
        } else {
            k10Var = new k10(2, 10);
        }
        d = k10Var;
    }

    public k10(int i, Set set) {
        this.a = i;
        hs5 q = hs5.q(set);
        this.c = q;
        vgf it = q.iterator();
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
        if (!(obj instanceof k10)) {
            return false;
        }
        k10 k10Var = (k10) obj;
        return this.a == k10Var.a && this.b == k10Var.b && Objects.equals(this.c, k10Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        hs5 hs5Var = this.c;
        return i + (hs5Var == null ? 0 : hs5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public k10(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
