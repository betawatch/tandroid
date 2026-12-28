// default package

import android.net.Uri;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class fl implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl b;

    public /* synthetic */ fl(hl hlVar, byte b) {
        this.a = b;
        this.b = hlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hl hlVar = this.b;
        switch (b) {
            case 0:
                hlVar.a.unregisterReceiver(hlVar.d);
                break;
            case 1:
                hlVar.a();
                break;
            default:
                Uri uri = hl.g;
                hlVar.b();
                break;
        }
    }
}
