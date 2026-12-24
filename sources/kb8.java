// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kb8 implements bkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dqc c;
    public final /* synthetic */ sv0 d;
    public final /* synthetic */ pb8 e;
    public final /* synthetic */ xpc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ b64 r;

    public /* synthetic */ kb8(int i, dqc dqcVar, sv0 sv0Var, pb8 pb8Var, xpc xpcVar, boolean z, boolean z2, b64 b64Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = dqcVar;
        this.d = sv0Var;
        this.e = pb8Var;
        this.f = xpcVar;
        this.h = z;
        this.n = z2;
        this.r = b64Var;
    }

    @Override // bkc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                qb8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                qb8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
