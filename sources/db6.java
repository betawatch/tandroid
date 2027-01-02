// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class db6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gb6 b;

    public /* synthetic */ db6(gb6 gb6Var, byte b) {
        this.a = b;
        this.b = gb6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        gb6 gb6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof k8d) {
                    rd7.w1(gb6Var.e).d4((k8d) tLObject, false);
                    break;
                }
                break;
            case 1:
                pm.h3(new vt5(gb6Var, tLObject, bvbVar, (byte) 20));
                break;
            case 2:
                int i = gb6Var.e;
                if (!(tLObject instanceof k8d)) {
                    if (bvbVar != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(bvbVar.text)) {
                        pm.h3(new eb6(gb6Var, (byte) 5));
                        break;
                    }
                } else {
                    k8d k8dVar = (k8d) tLObject;
                    rd7.w1(i).o4(k8dVar.users, false);
                    rd7.w1(i).h4(k8dVar.chats, false);
                    rd7.w1(i).d4(k8dVar, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof k8d) {
                    rd7.w1(gb6Var.e).d4((k8d) tLObject, false);
                    break;
                }
                break;
        }
    }
}
