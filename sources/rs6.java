// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ rs6(ss6 ss6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = ss6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cn.g3(new os6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                cn.g3(new os6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
