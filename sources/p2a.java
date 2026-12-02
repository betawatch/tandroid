// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class p2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r2a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ p2a(r2a r2aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = r2aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        r2a r2aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    z77 z77Var = new z77(r2aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    z77Var.C0 = true;
                    r2aVar.getSendMessagesHelper().j0(0L, z77Var, true);
                }
                break;
            default:
                r2aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    z77 z77Var2 = (z77) r2aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (z77Var2 != null) {
                        z77Var2.Z = true;
                    }
                }
                break;
        }
    }
}
