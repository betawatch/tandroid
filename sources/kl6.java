// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul6 b;

    public /* synthetic */ kl6(ul6 ul6Var, byte b) {
        this.a = b;
        this.b = ul6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        ul6 ul6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new hh6((Object) ul6Var, (Object) bvbVar, (byte) 12));
                break;
            default:
                pm.h3(new jl6(ul6Var, bvbVar, tLObject, (byte) 1));
                break;
        }
    }
}
