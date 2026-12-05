// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class n4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ n4a(p4a p4aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = p4aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    e97 e97Var = new e97(p4aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    e97Var.C0 = true;
                    p4aVar.getSendMessagesHelper().j0(0L, e97Var, true);
                }
                break;
            default:
                p4aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    e97 e97Var2 = (e97) p4aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (e97Var2 != null) {
                        e97Var2.Z = true;
                    }
                }
                break;
        }
    }
}
