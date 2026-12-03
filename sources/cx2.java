// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class cx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ cx2(jx2 jx2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = jx2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jx2 jx2Var = this.b;
                Utilities.e.b(new cx2(jx2Var, this.c, this.d, (byte) 1));
                if (!jx2Var.e) {
                    jx2Var.e = true;
                    pj7 messagesStorage = jx2Var.getMessagesStorage();
                    messagesStorage.a.b(new pi7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                jx2 jx2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                jx2Var2.l0 = hashMap;
                jx2Var2.m0 = hashMap2;
                break;
        }
    }
}
