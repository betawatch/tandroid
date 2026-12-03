// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    t87 t87Var = new t87(h3aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    t87Var.C0 = true;
                    h3aVar.getSendMessagesHelper().j0(0L, t87Var, true);
                }
                break;
            default:
                h3aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    t87 t87Var2 = (t87) h3aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (t87Var2 != null) {
                        t87Var2.Z = true;
                    }
                }
                break;
        }
    }
}
