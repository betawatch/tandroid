// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c68 implements bdc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ric c;
    public final /* synthetic */ mv0 d;
    public final /* synthetic */ h68 e;
    public final /* synthetic */ lic f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ g54 r;

    public /* synthetic */ c68(int i, ric ricVar, mv0 mv0Var, h68 h68Var, lic licVar, boolean z, boolean z2, g54 g54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ricVar;
        this.d = mv0Var;
        this.e = h68Var;
        this.f = licVar;
        this.h = z;
        this.n = z2;
        this.r = g54Var;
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
