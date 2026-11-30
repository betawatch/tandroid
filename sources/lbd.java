// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lbd implements vn {
    public static final lbd c;
    public final boolean a;
    public final String b;

    static {
        qkc qkcVar = new qkc((byte) 7, false);
        qkcVar.b = Boolean.FALSE;
        c = new lbd(qkcVar);
    }

    public lbd(qkc qkcVar) {
        this.a = ((Boolean) qkcVar.b).booleanValue();
        this.b = (String) qkcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lbd)) {
            return false;
        }
        lbd lbdVar = (lbd) obj;
        return txe.a(null, null) && this.a == lbdVar.a && txe.a(this.b, lbdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
