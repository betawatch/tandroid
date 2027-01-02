// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi1 b;

    public /* synthetic */ pi1(xi1 xi1Var, byte b) {
        this.a = b;
        this.b = xi1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        xi1 xi1Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new qi1(xi1Var, tLObject, (byte) 0));
                break;
            case 1:
                if (dja.b(xfb.b, tLObject)) {
                    pm.h3(new oi1(xi1Var, (byte) 5));
                    break;
                }
                break;
            case 2:
                pm.h3(new k11(xi1Var, bvbVar, (byte) 28));
                break;
            default:
                pm.h3(new vv0(xi1Var, bvbVar, tLObject, (byte) 20));
                break;
        }
    }
}
