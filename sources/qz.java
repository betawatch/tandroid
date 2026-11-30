// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qz {
    public static final qz d;
    public final int a;
    public final int b;
    public final aq5 c;

    static {
        qz qzVar;
        if (Build.VERSION.SDK_INT >= 33) {
            zp5 zp5Var = new zp5(4);
            for (int i = 1; i <= 10; i++) {
                zp5Var.c(Integer.valueOf(xec.t(i)));
            }
            qzVar = new qz(2, zp5Var.g());
        } else {
            qzVar = new qz(2, 10);
        }
        d = qzVar;
    }

    public qz(int i, Set set) {
        this.a = i;
        aq5 q = aq5.q(set);
        this.c = q;
        mcc it = q.iterator();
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
        aq5 aq5Var = this.c;
        return i + (aq5Var == null ? 0 : aq5Var.hashCode());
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
