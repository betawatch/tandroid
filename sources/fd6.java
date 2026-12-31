// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class fd6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id6 b;

    public /* synthetic */ fd6(id6 id6Var, byte b) {
        this.a = b;
        this.b = id6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        id6 id6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof g8d) {
                    gg7.w1(id6Var.e).d4((g8d) tLObject, false);
                    break;
                }
                break;
            case 1:
                pm.h3(new vv5(id6Var, tLObject, jxbVar, (byte) 20));
                break;
            case 2:
                int i = id6Var.e;
                if (!(tLObject instanceof g8d)) {
                    if (jxbVar != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(jxbVar.text)) {
                        pm.h3(new gd6(id6Var, (byte) 5));
                        break;
                    }
                } else {
                    g8d g8dVar = (g8d) tLObject;
                    gg7.w1(i).o4(g8dVar.users, false);
                    gg7.w1(i).h4(g8dVar.chats, false);
                    gg7.w1(i).d4(g8dVar, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof g8d) {
                    gg7.w1(id6Var.e).d4((g8d) tLObject, false);
                    break;
                }
                break;
        }
    }
}
