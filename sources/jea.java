// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lea b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ jea(lea leaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = leaVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        lea leaVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    ug7 ug7Var = new ug7(leaVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    ug7Var.C0 = true;
                    leaVar.getSendMessagesHelper().j0(0L, ug7Var, true);
                }
                break;
            default:
                leaVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ug7 ug7Var2 = (ug7) leaVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (ug7Var2 != null) {
                        ug7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
