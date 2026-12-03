// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class p00 {
    public static final p00 d;
    public final int a;
    public final int b;
    public final vs5 c;

    static {
        p00 p00Var;
        if (Build.VERSION.SDK_INT >= 33) {
            us5 us5Var = new us5(4);
            for (int i = 1; i <= 10; i++) {
                us5Var.c(Integer.valueOf(hic.t(i)));
            }
            p00Var = new p00(2, us5Var.g());
        } else {
            p00Var = new p00(2, 10);
        }
        d = p00Var;
    }

    public p00(int i, Set set) {
        this.a = i;
        vs5 q = vs5.q(set);
        this.c = q;
        vfc it = q.iterator();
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
        if (!(obj instanceof p00)) {
            return false;
        }
        p00 p00Var = (p00) obj;
        return this.a == p00Var.a && this.b == p00Var.b && Objects.equals(this.c, p00Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        vs5 vs5Var = this.c;
        return i + (vs5Var == null ? 0 : vs5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public p00(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
