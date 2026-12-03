// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class e3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g3a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ e3a(g3a g3aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = g3aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s87 s87Var = new s87(g3aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    s87Var.C0 = true;
                    g3aVar.getSendMessagesHelper().j0(0L, s87Var, true);
                }
                break;
            default:
                g3aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s87 s87Var2 = (s87) g3aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (s87Var2 != null) {
                        s87Var2.Z = true;
                    }
                }
                break;
        }
    }
}
