// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nkf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ nkf(hn2 hn2Var) {
        this.a = (Boolean) hn2Var.b;
        this.b = (Boolean) hn2Var.c;
        this.c = (Boolean) hn2Var.d;
        this.d = (Boolean) hn2Var.e;
        this.e = (Boolean) hn2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nkf)) {
            return false;
        }
        nkf nkfVar = (nkf) obj;
        return fye.a(this.a, nkfVar.a) && fye.a(this.b, nkfVar.b) && fye.a(this.c, nkfVar.c) && fye.a(this.d, nkfVar.d) && fye.a(this.e, nkfVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
