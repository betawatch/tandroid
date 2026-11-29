// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q00 {
    public static final q00 d;
    public final int a;
    public final int b;
    public final wq5 c;

    static {
        q00 q00Var;
        if (Build.VERSION.SDK_INT >= 33) {
            vq5 vq5Var = new vq5(4);
            for (int i = 1; i <= 10; i++) {
                vq5Var.c(Integer.valueOf(ifc.t(i)));
            }
            q00Var = new q00(2, vq5Var.g());
        } else {
            q00Var = new q00(2, 10);
        }
        d = q00Var;
    }

    public q00(int i, Set set) {
        this.a = i;
        wq5 q = wq5.q(set);
        this.c = q;
        xcc it = q.iterator();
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
        wq5 wq5Var = this.c;
        return i + (wq5Var == null ? 0 : wq5Var.hashCode());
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
