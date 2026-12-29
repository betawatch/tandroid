// default package

import android.net.Uri;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
