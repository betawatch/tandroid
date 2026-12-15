// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p98 implements chc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ rmc c;
    public final /* synthetic */ wv0 d;
    public final /* synthetic */ u98 e;
    public final /* synthetic */ lmc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ a64 r;

    public /* synthetic */ p98(int i, rmc rmcVar, wv0 wv0Var, u98 u98Var, lmc lmcVar, boolean z, boolean z2, a64 a64Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = rmcVar;
        this.d = wv0Var;
        this.e = u98Var;
        this.f = lmcVar;
        this.h = z;
        this.n = z2;
        this.r = a64Var;
    }

    @Override // chc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                v98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                v98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
