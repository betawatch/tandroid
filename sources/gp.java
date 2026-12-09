// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gp {
    public final int a;
    public final zo b;
    public final wo c;
    public final String d;

    public gp(zo zoVar, wo woVar, String str) {
        this.b = zoVar;
        this.c = woVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{zoVar, woVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gp)) {
            return false;
        }
        gp gpVar = (gp) obj;
        return m4f.a(this.b, gpVar.b) && m4f.a(this.c, gpVar.c) && m4f.a(this.d, gpVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
