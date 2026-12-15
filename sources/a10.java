// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a10 {
    public static final a10 d;
    public final int a;
    public final int b;
    public final lv5 c;

    static {
        a10 a10Var;
        if (Build.VERSION.SDK_INT >= 33) {
            kv5 kv5Var = new kv5(4);
            for (int i = 1; i <= 10; i++) {
                kv5Var.c(Integer.valueOf(pmc.t(i)));
            }
            a10Var = new a10(2, kv5Var.g());
        } else {
            a10Var = new a10(2, 10);
        }
        d = a10Var;
    }

    public a10(int i, Set set) {
        this.a = i;
        lv5 q = lv5.q(set);
        this.c = q;
        dkc it = q.iterator();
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
        if (!(obj instanceof a10)) {
            return false;
        }
        a10 a10Var = (a10) obj;
        return this.a == a10Var.a && this.b == a10Var.b && Objects.equals(this.c, a10Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        lv5 lv5Var = this.c;
        return i + (lv5Var == null ? 0 : lv5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public a10(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
