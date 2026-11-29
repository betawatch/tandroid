// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class n0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ n0a(p0a p0aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s67 s67Var = new s67(p0aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    s67Var.C0 = true;
                    p0aVar.getSendMessagesHelper().j0(0L, s67Var, true);
                }
                break;
            default:
                p0aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s67 s67Var2 = (s67) p0aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (s67Var2 != null) {
                        s67Var2.Z = true;
                    }
                }
                break;
        }
    }
}
