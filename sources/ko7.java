// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ko7 {
    public final vbc a;
    public final ecc b;
    public final dcc c;
    public final ngc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public hs4 h;

    public ko7(vbc vbcVar, ecc eccVar, dcc dccVar) {
        this.a = vbcVar;
        this.b = eccVar;
        this.c = dccVar;
        int i = vbcVar.b;
        hs4 hs4Var = vbcVar.g;
        this.e = i == 2;
        this.f = Objects.equals(hs4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(hs4Var.t) ? new ngc() : null;
    }
}
