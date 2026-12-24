// default package

import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class tg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ tg(cqc cqcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = cqcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(hashMap);
                break;
            default:
                cqcVar.a(hashMap);
                break;
        }
    }
}
