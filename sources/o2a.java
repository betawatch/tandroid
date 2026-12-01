// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class o2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ o2a(q2a q2aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = q2aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        q2a q2aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    a87 a87Var = new a87(q2aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    a87Var.C0 = true;
                    q2aVar.getSendMessagesHelper().j0(0L, a87Var, true);
                }
                break;
            default:
                q2aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    a87 a87Var2 = (a87) q2aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (a87Var2 != null) {
                        a87Var2.Z = true;
                    }
                }
                break;
        }
    }
}
