// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m58 implements gcc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ whc c;
    public final /* synthetic */ zu0 d;
    public final /* synthetic */ r58 e;
    public final /* synthetic */ qhc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ k44 r;

    public /* synthetic */ m58(int i, whc whcVar, zu0 zu0Var, r58 r58Var, qhc qhcVar, boolean z, boolean z2, k44 k44Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = whcVar;
        this.d = zu0Var;
        this.e = r58Var;
        this.f = qhcVar;
        this.h = z;
        this.n = z2;
        this.r = k44Var;
    }

    @Override // gcc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                s58.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                s58.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
