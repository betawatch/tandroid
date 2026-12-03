// default package

import android.net.Uri;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
