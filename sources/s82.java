// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s82 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b92 b;

    public /* synthetic */ s82(b92 b92Var, byte b) {
        this.a = b;
        this.b = b92Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        b92 b92Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new jo1(b92Var, bvbVar, tLObject, (byte) 15));
                break;
            case 1:
                pm.h3(new u82(b92Var, (byte) 1));
                break;
            default:
                b92Var.getClass();
                pm.h3(new u82(b92Var, (byte) 3));
                break;
        }
    }
}
