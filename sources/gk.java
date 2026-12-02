// default package

import android.net.Uri;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
