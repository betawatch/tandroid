// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rmh {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ rmh(iq2 iq2Var) {
        this.a = (Boolean) iq2Var.b;
        this.b = (Boolean) iq2Var.c;
        this.c = (Boolean) iq2Var.d;
        this.d = (Boolean) iq2Var.e;
        this.e = (Boolean) iq2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rmh)) {
            return false;
        }
        rmh rmhVar = (rmh) obj;
        return m1h.a(this.a, rmhVar.a) && m1h.a(this.b, rmhVar.b) && m1h.a(this.c, rmhVar.c) && m1h.a(this.d, rmhVar.d) && m1h.a(this.e, rmhVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
