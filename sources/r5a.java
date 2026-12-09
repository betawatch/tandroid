// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class r5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t5a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ r5a(t5a t5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t5aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        t5a t5aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    pa7 pa7Var = new pa7(t5aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    pa7Var.C0 = true;
                    t5aVar.getSendMessagesHelper().j0(0L, pa7Var, true);
                }
                break;
            default:
                t5aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    pa7 pa7Var2 = (pa7) t5aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (pa7Var2 != null) {
                        pa7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
