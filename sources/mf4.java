// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg4 b;

    public /* synthetic */ mf4(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ey3(kg4Var, tLObject, (byte) 28));
                break;
            default:
                kg4Var.getClass();
                gl.d3(new of4(kg4Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
