// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m68 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r78 b;

    public /* synthetic */ m68(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 5;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                r78Var.getClass();
                ul.e3(new ci7((Object) r78Var, (Object) tL_error, (Object) tLObject, (byte) 23));
                break;
            case 1:
                r78Var.getClass();
                ul.e3(new b58(r78Var, tL_error, (byte) 6));
                break;
            case 2:
                r78Var.getClass();
                ul.e3(new i68(r78Var, b2));
                break;
            default:
                ul.e3(new b58(r78Var, tLObject, b2));
                break;
        }
    }
}
