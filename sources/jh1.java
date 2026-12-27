// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh1 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ jh1(lh1 lh1Var, String str, int i, boolean z, uec uecVar, boolean z2) {
        this.f = lh1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = uecVar;
        this.e = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                an.h3(new kh1((lh1) obj2, this.d, tLObject, this.b, this.c, tL_error, (uec) obj, this.e));
                break;
            default:
                an.h3(new mz7((k08) obj2, tLObject, (g08) obj, this.b, this.c, this.d, this.e));
                break;
        }
    }

    public /* synthetic */ jh1(k08 k08Var, g08 g08Var, int i, boolean z, String str, boolean z2) {
        this.f = k08Var;
        this.g = g08Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
