// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg4 b;

    public /* synthetic */ nf4(fg4 fg4Var, byte b) {
        this.a = b;
        this.b = fg4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        fg4 fg4Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new of4(fg4Var, tLObject, (byte) 2));
                break;
            default:
                fg4Var.getClass();
                pm.h3(new pf4(fg4Var, bvbVar, tLObject, (byte) 0));
                break;
        }
    }
}
