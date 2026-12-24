// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class o8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q8a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ o8a(q8a q8aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = q8aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    fc7 fc7Var = new fc7(q8aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    fc7Var.C0 = true;
                    q8aVar.getSendMessagesHelper().j0(0L, fc7Var, true);
                }
                break;
            default:
                q8aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    fc7 fc7Var2 = (fc7) q8aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (fc7Var2 != null) {
                        fc7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
