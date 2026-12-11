// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class n88 implements jfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ykc c;
    public final /* synthetic */ wv0 d;
    public final /* synthetic */ s88 e;
    public final /* synthetic */ skc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ m54 r;

    public /* synthetic */ n88(int i, ykc ykcVar, wv0 wv0Var, s88 s88Var, skc skcVar, boolean z, boolean z2, m54 m54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ykcVar;
        this.d = wv0Var;
        this.e = s88Var;
        this.f = skcVar;
        this.h = z;
        this.n = z2;
        this.r = m54Var;
    }

    @Override // jfc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                t88.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                t88.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}
