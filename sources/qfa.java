// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfa b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ qfa(tfa tfaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = tfaVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    vh7 vh7Var = new vh7(tfaVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    vh7Var.C0 = true;
                    tfaVar.getSendMessagesHelper().j0(0L, vh7Var, true);
                }
                break;
            default:
                tfaVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vh7 vh7Var2 = (vh7) tfaVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (vh7Var2 != null) {
                        vh7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
