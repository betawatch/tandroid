// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ qv2(wv2 wv2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = wv2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wv2 wv2Var = this.b;
                Utilities.e.c(new qv2(wv2Var, this.c, this.d, (byte) 1));
                if (!wv2Var.e) {
                    wv2Var.e = true;
                    uh7 messagesStorage = wv2Var.getMessagesStorage();
                    messagesStorage.a.c(new ug7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                wv2 wv2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                wv2Var2.l0 = hashMap;
                wv2Var2.m0 = hashMap2;
                break;
        }
    }
}
