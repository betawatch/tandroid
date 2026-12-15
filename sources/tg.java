// default package

import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class tg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ tg(qmc qmcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(hashMap);
                break;
            default:
                qmcVar.a(hashMap);
                break;
        }
    }
}
