// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qz {
    public static final qz d;
    public final int a;
    public final int b;
    public final er5 c;

    static {
        qz qzVar;
        if (Build.VERSION.SDK_INT >= 33) {
            dr5 dr5Var = new dr5(4);
            for (int i = 1; i <= 10; i++) {
                dr5Var.c(Integer.valueOf(egc.t(i)));
            }
            qzVar = new qz(2, dr5Var.g());
        } else {
            qzVar = new qz(2, 10);
        }
        d = qzVar;
    }

    public qz(int i, Set set) {
        this.a = i;
        er5 q = er5.q(set);
        this.c = q;
        tdc it = q.iterator();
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
        if (!(obj instanceof qz)) {
            return false;
        }
        qz qzVar = (qz) obj;
        return this.a == qzVar.a && this.b == qzVar.b && Objects.equals(this.c, qzVar.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        er5 er5Var = this.c;
        return i + (er5Var == null ? 0 : er5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public qz(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
