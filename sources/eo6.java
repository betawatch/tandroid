// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ to6 b;

    public /* synthetic */ eo6(to6 to6Var, byte b) {
        this.a = b;
        this.b = to6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        to6 to6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new j86(to6Var, tL_error, (byte) 28));
                break;
            default:
                ul.e3(new do6(to6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
