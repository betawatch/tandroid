// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k58 implements ecc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ thc c;
    public final /* synthetic */ zu0 d;
    public final /* synthetic */ p58 e;
    public final /* synthetic */ nhc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ l44 r;

    public /* synthetic */ k58(int i, thc thcVar, zu0 zu0Var, p58 p58Var, nhc nhcVar, boolean z, boolean z2, l44 l44Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = thcVar;
        this.d = zu0Var;
        this.e = p58Var;
        this.f = nhcVar;
        this.h = z;
        this.n = z2;
        this.r = l44Var;
    }

    @Override // ecc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                q58.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                q58.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
