// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class v00 {
    public static final v00 d;
    public final int a;
    public final int b;
    public final kt5 c;

    static {
        v00 v00Var;
        if (Build.VERSION.SDK_INT >= 33) {
            jt5 jt5Var = new jt5(4);
            for (int i = 1; i <= 10; i++) {
                jt5Var.c(Integer.valueOf(dkc.t(i)));
            }
            v00Var = new v00(2, jt5Var.g());
        } else {
            v00Var = new v00(2, 10);
        }
        d = v00Var;
    }

    public v00(int i, Set set) {
        this.a = i;
        kt5 q = kt5.q(set);
        this.c = q;
        rhc it = q.iterator();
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
        if (!(obj instanceof v00)) {
            return false;
        }
        v00 v00Var = (v00) obj;
        return this.a == v00Var.a && this.b == v00Var.b && Objects.equals(this.c, v00Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        kt5 kt5Var = this.c;
        return i + (kt5Var == null ? 0 : kt5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public v00(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
