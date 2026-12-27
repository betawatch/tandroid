// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh1 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ kh1(mh1 mh1Var, String str, int i, boolean z, cgc cgcVar, boolean z2) {
        this.f = mh1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = cgcVar;
        this.e = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                an.h3(new lh1((mh1) obj2, this.d, tLObject, this.b, this.c, tL_error, (cgc) obj, this.e));
                break;
            default:
                an.h3(new a08((y08) obj2, tLObject, (u08) obj, this.b, this.c, this.d, this.e));
                break;
        }
    }

    public /* synthetic */ kh1(y08 y08Var, u08 u08Var, int i, boolean z, String str, boolean z2) {
        this.f = y08Var;
        this.g = u08Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
