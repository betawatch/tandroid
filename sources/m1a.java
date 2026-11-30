// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o1a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ m1a(o1a o1aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = o1aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    a77 a77Var = new a77(o1aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    a77Var.C0 = true;
                    o1aVar.getSendMessagesHelper().j0(0L, a77Var, true);
                }
                break;
            default:
                o1aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    a77 a77Var2 = (a77) o1aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (a77Var2 != null) {
                        a77Var2.Z = true;
                    }
                }
                break;
        }
    }
}
