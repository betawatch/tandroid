// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ov2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ ov2(uv2 uv2Var, HashMap hashMap, HashMap hashMap2, byte b) {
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
                Utilities.e.c(new ov2(uv2Var, this.c, this.d, (byte) 1));
                if (!uv2Var.e) {
                    uv2Var.e = true;
                    rg7 messagesStorage = uv2Var.getMessagesStorage();
                    messagesStorage.a.c(new rf7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                uv2 uv2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                uv2Var2.l0 = hashMap;
                uv2Var2.m0 = hashMap2;
                break;
        }
    }
}
