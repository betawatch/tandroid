// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mz0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz0 b;

    public /* synthetic */ mz0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                sz0 sz0Var = nz0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    pq7.v1(sz0Var.L).d4((TLRPC.TL_updates) tLObject, false);
                }
                cn.g3(new ry0(sz0Var, (byte) 16));
                break;
            default:
                cn.g3(new ky0(nz0Var, tLObject, tL_error, (byte) 1));
                break;
        }
    }
}
