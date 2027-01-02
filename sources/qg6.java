// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qg6(zg6 zg6Var, String str, byte b) {
        this.a = b;
        this.b = zg6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        String str = this.c;
        zg6 zg6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new rg6(zg6Var, bvbVar, str, tLObject));
                break;
            default:
                pm.h3(new rg6(zg6Var, bvbVar, tLObject, str));
                break;
        }
    }
}
