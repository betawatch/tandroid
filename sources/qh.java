// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ qh(d8f d8fVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = d8fVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(hashMap);
                break;
            default:
                d8fVar.a(hashMap);
                break;
        }
    }
}
