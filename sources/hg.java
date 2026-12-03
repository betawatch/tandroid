// default package

import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ hg(qic qicVar, HashMap hashMap, byte b) {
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
