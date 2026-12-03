// default package

import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pic b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ gg(pic picVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = picVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        pic picVar = this.b;
        switch (b) {
            case 0:
                picVar.a(hashMap);
                break;
            default:
                picVar.a(hashMap);
                break;
        }
    }
}
