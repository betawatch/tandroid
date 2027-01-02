// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg4 b;

    public /* synthetic */ iu5(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new vt5(kg4Var, bvbVar, tLObject, (byte) 2));
                break;
            default:
                pm.h3(new f65(kg4Var, bvbVar, (byte) 24));
                break;
        }
    }
}
