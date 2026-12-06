// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mj6(vj6 vj6Var, String str, byte b) {
        this.a = b;
        this.b = vj6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        vj6 vj6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new oj6(vj6Var, tL_error, str, tLObject));
                break;
            default:
                ul.e3(new oj6(vj6Var, tL_error, tLObject, str));
                break;
        }
    }
}
