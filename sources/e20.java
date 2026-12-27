// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e20 {
    public static final e20 d;
    public final int a;
    public final int b;
    public final d16 c;

    static {
        e20 e20Var;
        if (Build.VERSION.SDK_INT >= 33) {
            c16 c16Var = new c16(4);
            for (int i = 1; i <= 10; i++) {
                c16Var.c(Integer.valueOf(ufe.v(i)));
            }
            e20Var = new e20(2, c16Var.h());
        } else {
            e20Var = new e20(2, 10);
        }
        d = e20Var;
    }

    public e20(int i, Set set) {
        this.a = i;
        d16 q = d16.q(set);
        this.c = q;
        xce it = q.iterator();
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
        if (!(obj instanceof e20)) {
            return false;
        }
        e20 e20Var = (e20) obj;
        return this.a == e20Var.a && this.b == e20Var.b && Objects.equals(this.c, e20Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        d16 d16Var = this.c;
        return i + (d16Var == null ? 0 : d16Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public e20(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
