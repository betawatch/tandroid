// default package

import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qfc {
    public final cc0 a;
    public final String b;
    public final o64 c;
    public final gdc d;
    public final rfc e;

    public qfc(cc0 cc0Var, String str, o64 o64Var, gdc gdcVar, rfc rfcVar) {
        this.a = cc0Var;
        this.b = str;
        this.c = o64Var;
        this.d = gdcVar;
        this.e = rfcVar;
    }

    public final void a(ya0 ya0Var, sfc sfcVar) {
        gdc gdcVar = this.d;
        if (gdcVar == null) {
            zad.f("Null transformer");
            return;
        }
        rfc rfcVar = this.e;
        nf3 nf3Var = rfcVar.c;
        cc0 b = this.a.b(ya0Var.c);
        za0 za0Var = new za0();
        za0Var.h = new HashMap();
        za0Var.f = Long.valueOf(rfcVar.a.c());
        za0Var.g = Long.valueOf(rfcVar.b.c());
        za0Var.a = this.b;
        za0Var.e = new k64(this.c, (byte[]) gdcVar.apply(ya0Var.b));
        za0Var.c = ya0Var.a;
        sb0 sb0Var = ya0Var.d;
        if (sb0Var != null) {
            za0Var.d = sb0Var.a;
        }
        nf3Var.b.execute(new kp1(nf3Var, b, sfcVar, za0Var.b(), (byte) 12));
    }
}
