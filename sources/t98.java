// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t98 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ anc c;
    public final /* synthetic */ wv0 d;
    public final /* synthetic */ y98 e;
    public final /* synthetic */ umc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ d64 r;

    public /* synthetic */ t98(int i, anc ancVar, wv0 wv0Var, y98 y98Var, umc umcVar, boolean z, boolean z2, d64 d64Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ancVar;
        this.d = wv0Var;
        this.e = y98Var;
        this.f = umcVar;
        this.h = z;
        this.n = z2;
        this.r = d64Var;
    }

    @Override // lhc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                z98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                z98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
