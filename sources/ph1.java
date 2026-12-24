// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph1 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ph1(rh1 rh1Var, String str, int i, boolean z, TLRPC.TL_username tL_username, boolean z2) {
        this.f = rh1Var;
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
                cn.g3(new qh1((rh1) obj2, this.d, tLObject, this.b, this.c, tL_error, (TLRPC.TL_username) obj, this.e));
                break;
            default:
                cn.g3(new e08((c18) obj2, tLObject, (y08) obj, this.b, this.c, this.d, this.e));
                break;
        }
    }

    public /* synthetic */ ph1(c18 c18Var, y08 y08Var, int i, boolean z, String str, boolean z2) {
        this.f = c18Var;
        this.g = y08Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
