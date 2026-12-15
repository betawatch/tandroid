// default package

import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ tg(zmc zmcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = zmcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(hashMap);
                break;
            default:
                zmcVar.a(hashMap);
                break;
        }
    }
}
