// default package

import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class sg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ sg(xkc xkcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = xkcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.a(hashMap);
                break;
            default:
                xkcVar.a(hashMap);
                break;
        }
    }
}
