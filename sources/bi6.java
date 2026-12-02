// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ bi6(ki6 ki6Var, String str, byte b) {
        this.a = b;
        this.b = ki6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        ki6 ki6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new di6(ki6Var, tL_error, str, tLObject));
                break;
            default:
                gl.d3(new di6(ki6Var, tL_error, tLObject, str));
                break;
        }
    }
}
