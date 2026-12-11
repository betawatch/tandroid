// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        return d4f.a(this.b, gpVar.b) && d4f.a(this.c, gpVar.c) && d4f.a(this.d, gpVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
