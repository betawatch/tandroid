// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class t6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v6a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ t6a(v6a v6aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = v6aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        v6a v6aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    db7 db7Var = new db7(v6aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    db7Var.C0 = true;
                    v6aVar.getSendMessagesHelper().j0(0L, db7Var, true);
                }
                break;
            default:
                v6aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    db7 db7Var2 = (db7) v6aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (db7Var2 != null) {
                        db7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
