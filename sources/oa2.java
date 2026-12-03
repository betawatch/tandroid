// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ va2 b;

    public /* synthetic */ oa2(va2 va2Var, byte b) {
        this.a = b;
        this.b = va2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new ko1(va2Var, tL_error, tLObject, (byte) 16));
                break;
            case 1:
                pl.e3(new qa2(va2Var, (byte) 1));
                break;
            default:
                va2Var.getClass();
                pl.e3(new qa2(va2Var, (byte) 4));
                break;
        }
    }
}
