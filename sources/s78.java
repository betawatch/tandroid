// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class s78 implements xec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ nkc c;
    public final /* synthetic */ rv0 d;
    public final /* synthetic */ x78 e;
    public final /* synthetic */ hkc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ k54 r;

    public /* synthetic */ s78(int i, nkc nkcVar, rv0 rv0Var, x78 x78Var, hkc hkcVar, boolean z, boolean z2, k54 k54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = nkcVar;
        this.d = rv0Var;
        this.e = x78Var;
        this.f = hkcVar;
        this.h = z;
        this.n = z2;
        this.r = k54Var;
    }

    @Override // xec
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                y78.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                y78.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
