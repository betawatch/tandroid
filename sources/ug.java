// default package

import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ug implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ ug(yvc yvcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = yvcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(hashMap);
                break;
            default:
                yvcVar.a(hashMap);
                break;
        }
    }
}
