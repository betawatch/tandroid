// default package

import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class tg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ tg(cnc cncVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = cncVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(hashMap);
                break;
            default:
                cncVar.a(hashMap);
                break;
        }
    }
}
