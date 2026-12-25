// default package

import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class uh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ uh(cxc cxcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = cxcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                cxcVar.a(hashMap);
                break;
            default:
                cxcVar.a(hashMap);
                break;
        }
    }
}
