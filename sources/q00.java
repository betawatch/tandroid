// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class q00 {
    public static final q00 d;
    public final int a;
    public final int b;
    public final dt5 c;

    static {
        q00 q00Var;
        if (Build.VERSION.SDK_INT >= 33) {
            ct5 ct5Var = new ct5(4);
            for (int i = 1; i <= 10; i++) {
                ct5Var.c(Integer.valueOf(wjc.t(i)));
            }
            q00Var = new q00(2, ct5Var.g());
        } else {
            q00Var = new q00(2, 10);
        }
        d = q00Var;
    }

    public q00(int i, Set set) {
        this.a = i;
        dt5 q = dt5.q(set);
        this.c = q;
        khc it = q.iterator();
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
        if (!(obj instanceof q00)) {
            return false;
        }
        q00 q00Var = (q00) obj;
        return this.a == q00Var.a && this.b == q00Var.b && Objects.equals(this.c, q00Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        dt5 dt5Var = this.c;
        return i + (dt5Var == null ? 0 : dt5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public q00(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
