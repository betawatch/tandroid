// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg1 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ cg1(eg1 eg1Var, String str, int i, boolean z, g1d g1dVar, boolean z2) {
        this.f = eg1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = g1dVar;
        this.e = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                nm.h3(new dg1((eg1) obj2, this.d, tLObject, this.b, this.c, tL_error, (g1d) obj, this.e));
                break;
            default:
                nm.h3(new us7((st7) obj2, tLObject, (ot7) obj, this.b, this.c, this.d, this.e));
                break;
        }
    }

    public /* synthetic */ cg1(st7 st7Var, ot7 ot7Var, int i, boolean z, String str, boolean z2) {
        this.f = st7Var;
        this.g = ot7Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
