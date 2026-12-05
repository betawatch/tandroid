// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l78 implements qec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ gkc c;
    public final /* synthetic */ mv0 d;
    public final /* synthetic */ q78 e;
    public final /* synthetic */ akc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ g54 r;

    public /* synthetic */ l78(int i, gkc gkcVar, mv0 mv0Var, q78 q78Var, akc akcVar, boolean z, boolean z2, g54 g54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = gkcVar;
        this.d = mv0Var;
        this.e = q78Var;
        this.f = akcVar;
        this.h = z;
        this.n = z2;
        this.r = g54Var;
    }

    @Override // qec
    public final void j(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                r78.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                r78.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
