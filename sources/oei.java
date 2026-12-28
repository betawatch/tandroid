// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class oei {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ oei(un2 un2Var) {
        this.a = (Boolean) un2Var.b;
        this.b = (Boolean) un2Var.c;
        this.c = (Boolean) un2Var.d;
        this.d = (Boolean) un2Var.e;
        this.e = (Boolean) un2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oei)) {
            return false;
        }
        oei oeiVar = (oei) obj;
        return tth.a(this.a, oeiVar.a) && tth.a(this.b, oeiVar.b) && tth.a(this.c, oeiVar.c) && tth.a(this.d, oeiVar.d) && tth.a(this.e, oeiVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
