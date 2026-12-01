// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class c00 {
    public static final c00 d;
    public final int a;
    public final int b;
    public final bs5 c;

    static {
        c00 c00Var;
        if (Build.VERSION.SDK_INT >= 33) {
            as5 as5Var = new as5(4);
            for (int i = 1; i <= 10; i++) {
                as5Var.c(Integer.valueOf(jhc.t(i)));
            }
            c00Var = new c00(2, as5Var.g());
        } else {
            c00Var = new c00(2, 10);
        }
        d = c00Var;
    }

    public c00(int i, Set set) {
        this.a = i;
        bs5 q = bs5.q(set);
        this.c = q;
        yec it = q.iterator();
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
        if (!(obj instanceof c00)) {
            return false;
        }
        c00 c00Var = (c00) obj;
        return this.a == c00Var.a && this.b == c00Var.b && Objects.equals(this.c, c00Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        bs5 bs5Var = this.c;
        return i + (bs5Var == null ? 0 : bs5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public c00(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
