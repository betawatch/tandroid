// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bkf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ bkf(jm2 jm2Var) {
        this.a = (Boolean) jm2Var.b;
        this.b = (Boolean) jm2Var.c;
        this.c = (Boolean) jm2Var.d;
        this.d = (Boolean) jm2Var.e;
        this.e = (Boolean) jm2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bkf)) {
            return false;
        }
        bkf bkfVar = (bkf) obj;
        return txe.a(this.a, bkfVar.a) && txe.a(this.b, bkfVar.b) && txe.a(this.c, bkfVar.c) && txe.a(this.d, bkfVar.d) && txe.a(this.e, bkfVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
