// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class q6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s6a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ q6a(s6a s6aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = s6aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        s6a s6aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    ab7 ab7Var = new ab7(s6aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    ab7Var.C0 = true;
                    s6aVar.getSendMessagesHelper().j0(0L, ab7Var, true);
                }
                break;
            default:
                s6aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ab7 ab7Var2 = (ab7) s6aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (ab7Var2 != null) {
                        ab7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
