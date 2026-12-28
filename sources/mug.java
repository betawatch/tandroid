// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mug {
    public final o7i a;
    public final Boolean b;
    public final oei c;

    public /* synthetic */ mug(y7g y7gVar) {
        this.a = (o7i) y7gVar.b;
        this.b = (Boolean) y7gVar.c;
        this.c = (oei) y7gVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mug)) {
            return false;
        }
        mug mugVar = (mug) obj;
        return tth.a(this.a, mugVar.a) && tth.a(this.b, mugVar.b) && tth.a(null, null) && tth.a(this.c, mugVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
