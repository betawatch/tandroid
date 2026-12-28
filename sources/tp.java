// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tp {
    public final int a;
    public final mp b;
    public final jp c;
    public final String d;

    public tp(mp mpVar, jp jpVar, String str) {
        this.b = mpVar;
        this.c = jpVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{mpVar, jpVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tp)) {
            return false;
        }
        tp tpVar = (tp) obj;
        return tth.a(this.b, tpVar.b) && tth.a(this.c, tpVar.c) && tth.a(this.d, tpVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
