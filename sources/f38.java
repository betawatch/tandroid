// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f38 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i48 b;

    public /* synthetic */ f38(i48 i48Var, byte b) {
        this.a = b;
        this.b = i48Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        byte b2 = 4;
        i48 i48Var = this.b;
        switch (b) {
            case 0:
                i48Var.getClass();
                pm.h3(new uv7(i48Var, bvbVar, tLObject, b2));
                break;
            case 1:
                i48Var.getClass();
                pm.h3(new qo7(i48Var, bvbVar, (byte) 27));
                break;
            case 2:
                i48Var.getClass();
                pm.h3(new b38(i48Var, b2));
                break;
            default:
                pm.h3(new qo7(i48Var, tLObject, (byte) 26));
                break;
        }
    }
}
