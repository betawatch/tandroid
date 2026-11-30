// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f92 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m92 b;

    public /* synthetic */ f92(m92 m92Var, byte b) {
        this.a = b;
        this.b = m92Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new qn1(m92Var, tL_error, tLObject));
                break;
            case 1:
                gl.d3(new h92(m92Var, (byte) 1));
                break;
            default:
                m92Var.getClass();
                gl.d3(new h92(m92Var, (byte) 4));
                break;
        }
    }
}
