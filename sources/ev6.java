// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class ev6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ bg0 d;

    public /* synthetic */ ev6(bg0 bg0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = bg0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bg0 bg0Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new v61(bg0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                gl.d3(new v61(bg0Var, (Object) tLObject, this.b, this.c, (byte) 5));
                break;
        }
    }
}
