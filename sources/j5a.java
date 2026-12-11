// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class j5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ j5a(l5a l5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    ca7 ca7Var = new ca7(l5aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    ca7Var.C0 = true;
                    l5aVar.getSendMessagesHelper().j0(0L, ca7Var, true);
                }
                break;
            default:
                l5aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ca7 ca7Var2 = (ca7) l5aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (ca7Var2 != null) {
                        ca7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
