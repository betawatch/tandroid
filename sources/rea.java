// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class rea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uea b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ rea(uea ueaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ueaVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        uea ueaVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    hh7 hh7Var = new hh7(ueaVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    hh7Var.C0 = true;
                    ueaVar.getSendMessagesHelper().j0(0L, hh7Var, true);
                }
                break;
            default:
                ueaVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hh7 hh7Var2 = (hh7) ueaVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (hh7Var2 != null) {
                        hh7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
