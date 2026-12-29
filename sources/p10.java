// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p10 {
    public static final p10 d;
    public final int a;
    public final int b;
    public final rv5 c;

    static {
        p10 p10Var;
        if (Build.VERSION.SDK_INT >= 33) {
            qv5 qv5Var = new qv5(4);
            for (int i = 1; i <= 10; i++) {
                qv5Var.c(Integer.valueOf(lbf.v(i)));
            }
            p10Var = new p10(2, qv5Var.h());
        } else {
            p10Var = new p10(2, 10);
        }
        d = p10Var;
    }

    public p10(int i, Set set) {
        this.a = i;
        rv5 q = rv5.q(set);
        this.c = q;
        s8f it = q.iterator();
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
        if (!(obj instanceof p10)) {
            return false;
        }
        p10 p10Var = (p10) obj;
        return this.a == p10Var.a && this.b == p10Var.b && Objects.equals(this.c, p10Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        rv5 rv5Var = this.c;
        return i + (rv5Var == null ? 0 : rv5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public p10(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
