// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class nv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ nv2(uv2 uv2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = uv2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                uv2 uv2Var = this.b;
                Utilities.e.b(new nv2(uv2Var, this.c, this.d, (byte) 1));
                if (!uv2Var.e) {
                    uv2Var.e = true;
                    wi7 messagesStorage = uv2Var.getMessagesStorage();
                    messagesStorage.a.b(new wh7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                uv2 uv2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                uv2Var2.o0 = hashMap;
                uv2Var2.p0 = hashMap2;
                break;
        }
    }
}
