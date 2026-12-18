// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mg8 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ zvc c;
    public final /* synthetic */ kw0 d;
    public final /* synthetic */ rg8 e;
    public final /* synthetic */ tvc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ w84 r;

    public /* synthetic */ mg8(int i, zvc zvcVar, kw0 kw0Var, rg8 rg8Var, tvc tvcVar, boolean z, boolean z2, w84 w84Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = zvcVar;
        this.d = kw0Var;
        this.e = rg8Var;
        this.f = tvcVar;
        this.h = z;
        this.n = z2;
        this.r = w84Var;
    }

    @Override // cqc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                sg8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                sg8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
