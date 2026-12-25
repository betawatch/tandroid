// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh1 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ nh1(ph1 ph1Var, String str, int i, boolean z, TLRPC.TL_username tL_username, boolean z2) {
        this.f = ph1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = tL_username;
        this.e = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                cn.g3(new oh1((ph1) obj2, this.d, tLObject, this.b, this.c, tL_error, (TLRPC.TL_username) obj, this.e));
                break;
            default:
                cn.g3(new qz7((o08) obj2, tLObject, (k08) obj, this.b, this.c, this.d, this.e));
                break;
        }
    }

    public /* synthetic */ nh1(o08 o08Var, k08 k08Var, int i, boolean z, String str, boolean z2) {
        this.f = o08Var;
        this.g = k08Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
