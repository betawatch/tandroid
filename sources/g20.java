// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g20 {
    public static final g20 d;
    public final int a;
    public final int b;
    public final n16 c;

    static {
        g20 g20Var;
        if (Build.VERSION.SDK_INT >= 33) {
            m16 m16Var = new m16(4);
            for (int i = 1; i <= 10; i++) {
                m16Var.c(Integer.valueOf(ayc.v(i)));
            }
            g20Var = new g20(2, m16Var.h());
        } else {
            g20Var = new g20(2, 10);
        }
        d = g20Var;
    }

    public g20(int i, Set set) {
        this.a = i;
        n16 q = n16.q(set);
        this.c = q;
        fvc it = q.iterator();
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
        if (!(obj instanceof g20)) {
            return false;
        }
        g20 g20Var = (g20) obj;
        return this.a == g20Var.a && this.b == g20Var.b && Objects.equals(this.c, g20Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        n16 n16Var = this.c;
        return i + (n16Var == null ? 0 : n16Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public g20(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
