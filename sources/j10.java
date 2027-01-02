// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j10 {
    public static final j10 d;
    public final int a;
    public final int b;
    public final jq5 c;

    static {
        j10 j10Var;
        if (Build.VERSION.SDK_INT >= 33) {
            iq5 iq5Var = new iq5(4);
            for (int i = 1; i <= 10; i++) {
                iq5Var.f(Integer.valueOf(ojf.v(i)));
            }
            j10Var = new j10(2, iq5Var.h());
        } else {
            j10Var = new j10(2, 10);
        }
        d = j10Var;
    }

    public j10(int i, Set set) {
        this.a = i;
        jq5 q = jq5.q(set);
        this.c = q;
        ugf it = q.iterator();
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
        if (!(obj instanceof j10)) {
            return false;
        }
        j10 j10Var = (j10) obj;
        return this.a == j10Var.a && this.b == j10Var.b && Objects.equals(this.c, j10Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        jq5 jq5Var = this.c;
        return i + (jq5Var == null ? 0 : jq5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public j10(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
