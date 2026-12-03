// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class f3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ f3a(h3a h3aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    u87 u87Var = new u87(h3aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    u87Var.C0 = true;
                    h3aVar.getSendMessagesHelper().j0(0L, u87Var, true);
                }
                break;
            default:
                h3aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    u87 u87Var2 = (u87) h3aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (u87Var2 != null) {
                        u87Var2.Z = true;
                    }
                }
                break;
        }
    }
}
