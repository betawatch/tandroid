// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class q00 {
    public static final q00 d;
    public final int a;
    public final int b;
    public final ws5 c;

    static {
        q00 q00Var;
        if (Build.VERSION.SDK_INT >= 33) {
            vs5 vs5Var = new vs5(4);
            for (int i = 1; i <= 10; i++) {
                vs5Var.c(Integer.valueOf(hic.t(i)));
            }
            q00Var = new q00(2, vs5Var.g());
        } else {
            q00Var = new q00(2, 10);
        }
        d = q00Var;
    }

    public q00(int i, Set set) {
        this.a = i;
        ws5 q = ws5.q(set);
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
        if (!(obj instanceof q00)) {
            return false;
        }
        q00 q00Var = (q00) obj;
        return this.a == q00Var.a && this.b == q00Var.b && Objects.equals(this.c, q00Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        ws5 ws5Var = this.c;
        return i + (ws5Var == null ? 0 : ws5Var.hashCode());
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
