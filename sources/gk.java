// default package

import android.net.Uri;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class gk implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik b;

    public /* synthetic */ gk(ik ikVar, byte b) {
        this.a = b;
        this.b = ikVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ik ikVar = this.b;
        switch (b) {
            case 0:
                ikVar.a.unregisterReceiver(ikVar.d);
                break;
            case 1:
                ikVar.a();
                break;
            default:
                Uri uri = ik.g;
                ikVar.b();
                break;
        }
    }
}
