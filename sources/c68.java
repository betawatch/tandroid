// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class c68 implements bdc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ric c;
    public final /* synthetic */ lv0 d;
    public final /* synthetic */ h68 e;
    public final /* synthetic */ lic f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ f54 r;

    public /* synthetic */ c68(int i, ric ricVar, lv0 lv0Var, h68 h68Var, lic licVar, boolean z, boolean z2, f54 f54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ricVar;
        this.d = lv0Var;
        this.e = h68Var;
        this.f = licVar;
        this.h = z;
        this.n = z2;
        this.r = f54Var;
    }

    @Override // bdc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                i68.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                i68.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
