// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pud {
    public final iq a;
    public final pg4 b;

    public /* synthetic */ pud(iq iqVar, pg4 pg4Var) {
        this.a = iqVar;
        this.b = pg4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pud)) {
            return false;
        }
        pud pudVar = (pud) obj;
        return tjf.a(this.a, pudVar.a) && tjf.a(this.b, pudVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        ct4 ct4Var = new ct4(this);
        ct4Var.b(this.a, "key");
        ct4Var.b(this.b, "feature");
        return ct4Var.toString();
    }
}
