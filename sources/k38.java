// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k38 implements cac {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ sfc c;
    public final /* synthetic */ nv0 d;
    public final /* synthetic */ p38 e;
    public final /* synthetic */ mfc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ h44 r;

    public /* synthetic */ k38(int i, sfc sfcVar, nv0 nv0Var, p38 p38Var, mfc mfcVar, boolean z, boolean z2, h44 h44Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = sfcVar;
        this.d = nv0Var;
        this.e = p38Var;
        this.f = mfcVar;
        this.h = z;
        this.n = z2;
        this.r = h44Var;
    }

    @Override // cac
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                q38.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                q38.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
