// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ip5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ip5(float f, int i, String str, String str2) {
        int i2 = mme.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ip5)) {
            return false;
        }
        ip5 ip5Var = (ip5) obj;
        return r0f.a(this.a, ip5Var.a) && Float.compare(this.b, ip5Var.b) == 0 && this.c == ip5Var.c && r0f.a(this.d, ip5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        boolean z = false;
        mxd mxdVar = new mxd(ip5.class.getSimpleName(), (byte) 0);
        byte b = 27;
        gs9 gs9Var = new gs9(b, z);
        ((gs9) mxdVar.d).d = gs9Var;
        mxdVar.d = gs9Var;
        gs9Var.c = this.a;
        gs9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        pld pldVar = new pld(b, z);
        ((gs9) mxdVar.d).d = pldVar;
        mxdVar.d = pldVar;
        pldVar.c = valueOf;
        pldVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        pld pldVar2 = new pld(b, z);
        ((gs9) mxdVar.d).d = pldVar2;
        pldVar2.c = valueOf2;
        pldVar2.b = "index";
        gs9 gs9Var2 = new gs9(b, z);
        pldVar2.d = gs9Var2;
        mxdVar.d = gs9Var2;
        gs9Var2.c = this.d;
        gs9Var2.b = "mid";
        return mxdVar.toString();
    }
}
