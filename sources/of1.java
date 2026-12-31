// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class of1 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ of1(qf1 qf1Var, String str, int i, boolean z, sad sadVar, boolean z2) {
        this.f = qf1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = sadVar;
        this.e = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                pm.h3(new pf1((qf1) obj2, this.d, tLObject, this.b, this.c, jxbVar, (sad) obj, this.e));
                break;
            default:
                pm.h3(new vp7((rq7) obj2, tLObject, (nq7) obj, this.b, this.c, this.d, this.e));
                break;
        }
    }

    public /* synthetic */ of1(rq7 rq7Var, nq7 nq7Var, int i, boolean z, String str, boolean z2) {
        this.f = rq7Var;
        this.g = nq7Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
