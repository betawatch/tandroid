// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a10 {
    public static final a10 d;
    public final int a;
    public final int b;
    public final kv5 c;

    static {
        a10 a10Var;
        if (Build.VERSION.SDK_INT >= 33) {
            jv5 jv5Var = new jv5(4);
            for (int i = 1; i <= 10; i++) {
                jv5Var.c(Integer.valueOf(nmc.t(i)));
            }
            a10Var = new a10(2, jv5Var.g());
        } else {
            a10Var = new a10(2, 10);
        }
        d = a10Var;
    }

    public a10(int i, Set set) {
        this.a = i;
        kv5 q = kv5.q(set);
        this.c = q;
        bkc it = q.iterator();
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
        kv5 kv5Var = this.c;
        return i + (kv5Var == null ? 0 : kv5Var.hashCode());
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
