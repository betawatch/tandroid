// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo7 b;

    public /* synthetic */ hn7(eo7 eo7Var, byte b) {
        this.a = b;
        this.b = eo7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        eo7 eo7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new kd7(eo7Var, tLObject, (byte) 24));
                break;
            default:
                if (!(tLObject instanceof k8d)) {
                    eo7Var.getClass();
                    break;
                } else {
                    eo7Var.getMessagesController().d4((k8d) tLObject, false);
                    break;
                }
        }
    }
}
