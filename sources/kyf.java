// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kyf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lyf b;

    public /* synthetic */ kyf(lyf lyfVar, byte b) {
        this.a = b;
        this.b = lyfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lyf lyfVar = this.b;
        switch (b) {
            case 0:
                z zVar = lyfVar.e;
                if (zVar != null) {
                    zVar.f(lyfVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = lyfVar.e;
                if (zVar2 != null) {
                    zVar2.f(lyfVar.w);
                    break;
                }
                break;
        }
    }
}
