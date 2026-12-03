// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij1 b;

    public /* synthetic */ bj1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ij1 ij1Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new y31(ij1Var, tLObject, (byte) 26));
                break;
            case 1:
                pl.e3(new y31(ij1Var, tL_error, (byte) 25));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pl.e3(new zi1(ij1Var, (byte) 3));
                    break;
                }
                break;
            default:
                pl.e3(new sv0(ij1Var, tL_error, tLObject, (byte) 20));
                break;
        }
    }
}
