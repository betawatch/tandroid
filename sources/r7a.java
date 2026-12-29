// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class r7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ r7a(t7a t7aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        t7a t7aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    dc7 dc7Var = new dc7(t7aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    dc7Var.C0 = true;
                    t7aVar.getSendMessagesHelper().j0(0L, dc7Var, true);
                }
                break;
            default:
                t7aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dc7 dc7Var2 = (dc7) t7aVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (dc7Var2 != null) {
                        dc7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
