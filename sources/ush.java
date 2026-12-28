// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ush {
    public final ksh a;
    public final Integer b;

    public /* synthetic */ ush(ck9 ck9Var) {
        this.a = (ksh) ck9Var.b;
        this.b = (Integer) ck9Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ush)) {
            return false;
        }
        ush ushVar = (ush) obj;
        return tth.a(this.a, ushVar.a) && tth.a(this.b, ushVar.b) && tth.a(null, null) && tth.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
