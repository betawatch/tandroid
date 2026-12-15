// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ps5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ps5(float f, int i, String str, String str2) {
        int i2 = kre.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ps5)) {
            return false;
        }
        ps5 ps5Var = (ps5) obj;
        return x5f.a(this.a, ps5Var.a) && Float.compare(this.b, ps5Var.b) == 0 && this.c == ps5Var.c && x5f.a(this.d, ps5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        pxd pxdVar = new pxd(ps5.class.getSimpleName(), (byte) 2);
        byte b = 29;
        ym9 ym9Var = new ym9(b);
        ((ym9) pxdVar.d).d = ym9Var;
        pxdVar.d = ym9Var;
        ym9Var.c = this.a;
        ym9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        oqd oqdVar = new oqd(b);
        ((ym9) pxdVar.d).d = oqdVar;
        pxdVar.d = oqdVar;
        oqdVar.c = valueOf;
        oqdVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        oqd oqdVar2 = new oqd(b);
        ((ym9) pxdVar.d).d = oqdVar2;
        oqdVar2.c = valueOf2;
        oqdVar2.b = "index";
        ym9 ym9Var2 = new ym9(b);
        oqdVar2.d = ym9Var2;
        pxdVar.d = ym9Var2;
        ym9Var2.c = this.d;
        ym9Var2.b = "mid";
        return pxdVar.toString();
    }
}
