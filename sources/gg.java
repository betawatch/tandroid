// default package

import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ gg(qic qicVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(hashMap);
                break;
            default:
                qicVar.a(hashMap);
                break;
        }
    }
}
