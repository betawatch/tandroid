// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class frg {
    public final zuh a;
    public final Boolean b;
    public final mzh c;

    public /* synthetic */ frg(y7g y7gVar) {
        this.a = (zuh) y7gVar.b;
        this.b = (Boolean) y7gVar.c;
        this.c = (mzh) y7gVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof frg)) {
            return false;
        }
        frg frgVar = (frg) obj;
        return tth.a(this.a, frgVar.a) && tth.a(this.b, frgVar.b) && tth.a(null, null) && tth.a(this.c, frgVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
