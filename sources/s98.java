// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s98 implements jhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ymc c;
    public final /* synthetic */ wv0 d;
    public final /* synthetic */ x98 e;
    public final /* synthetic */ smc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ c64 r;

    public /* synthetic */ s98(int i, ymc ymcVar, wv0 wv0Var, x98 x98Var, smc smcVar, boolean z, boolean z2, c64 c64Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ymcVar;
        this.d = wv0Var;
        this.e = x98Var;
        this.f = smcVar;
        this.h = z;
        this.n = z2;
        this.r = c64Var;
    }

    @Override // jhc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                y98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                y98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
