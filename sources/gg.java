// default package

import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
