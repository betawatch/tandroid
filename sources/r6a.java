// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class r6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t6a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ r6a(t6a t6aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t6aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        t6a t6aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    bb7 bb7Var = new bb7(t6aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    bb7Var.C0 = true;
                    t6aVar.getSendMessagesHelper().j0(0L, bb7Var, true);
                }
                break;
            default:
                t6aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    bb7 bb7Var2 = (bb7) t6aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (bb7Var2 != null) {
                        bb7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
