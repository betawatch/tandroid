// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b68 implements adc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qic c;
    public final /* synthetic */ lv0 d;
    public final /* synthetic */ g68 e;
    public final /* synthetic */ kic f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ f54 r;

    public /* synthetic */ b68(int i, qic qicVar, lv0 lv0Var, g68 g68Var, kic kicVar, boolean z, boolean z2, f54 f54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = qicVar;
        this.d = lv0Var;
        this.e = g68Var;
        this.f = kicVar;
        this.h = z;
        this.n = z2;
        this.r = f54Var;
    }

    @Override // adc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                h68.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                h68.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
