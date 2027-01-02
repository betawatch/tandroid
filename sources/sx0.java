// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class sx0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi4 b;

    public /* synthetic */ sx0(mi4 mi4Var, byte b) {
        this.a = b;
        this.b = mi4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        mi4 mi4Var = this.b;
        switch (b) {
            case 0:
                xx0 xx0Var = (xx0) mi4Var.e;
                if (tLObject instanceof p8d) {
                    rd7.w1(xx0Var.L).d4((p8d) tLObject, false);
                }
                pm.h3(new xw0(xx0Var, (byte) 16));
                break;
            default:
                pm.h3(new vv0(mi4Var, tLObject, bvbVar, (byte) 2));
                break;
        }
    }
}
