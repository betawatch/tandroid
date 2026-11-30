// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a38 implements s9c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ hfc c;
    public final /* synthetic */ nu0 d;
    public final /* synthetic */ f38 e;
    public final /* synthetic */ bfc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ l34 r;

    public /* synthetic */ a38(int i, hfc hfcVar, nu0 nu0Var, f38 f38Var, bfc bfcVar, boolean z, boolean z2, l34 l34Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = hfcVar;
        this.d = nu0Var;
        this.e = f38Var;
        this.f = bfcVar;
        this.h = z;
        this.n = z2;
        this.r = l34Var;
    }

    @Override // s9c
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                g38.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                g38.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
