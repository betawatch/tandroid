// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class pu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ pu2(wu2 wu2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = wu2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wu2 wu2Var = this.b;
                Utilities.e.b(new pu2(wu2Var, this.c, this.d, (byte) 1));
                if (!wu2Var.e) {
                    wu2Var.e = true;
                    hg7 messagesStorage = wu2Var.getMessagesStorage();
                    messagesStorage.a.b(new hf7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                wu2 wu2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                wu2Var2.o0 = hashMap;
                wu2Var2.p0 = hashMap2;
                break;
        }
    }
}
