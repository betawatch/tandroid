// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h48 implements zac {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ogc c;
    public final /* synthetic */ nu0 d;
    public final /* synthetic */ m48 e;
    public final /* synthetic */ igc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ o34 r;

    public /* synthetic */ h48(int i, ogc ogcVar, nu0 nu0Var, m48 m48Var, igc igcVar, boolean z, boolean z2, o34 o34Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ogcVar;
        this.d = nu0Var;
        this.e = m48Var;
        this.f = igcVar;
        this.h = z;
        this.n = z2;
        this.r = o34Var;
    }

    @Override // zac
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                n48.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                n48.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
