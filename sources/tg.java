// default package

import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
