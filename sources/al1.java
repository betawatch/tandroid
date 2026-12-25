// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class al1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl1 b;

    public /* synthetic */ al1(jl1 jl1Var, byte b) {
        this.a = b;
        this.b = jl1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jl1 jl1Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new f31(jl1Var, tLObject, (byte) 29));
                break;
            case 1:
                cn.g3(new f31(jl1Var, tL_error, (byte) 28));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cn.g3(new zk1(jl1Var, (byte) 5));
                    break;
                }
                break;
            default:
                cn.g3(new jy0(jl1Var, tL_error, tLObject, (byte) 19));
                break;
        }
    }
}
