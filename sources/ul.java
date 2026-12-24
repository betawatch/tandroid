// default package

import android.net.Uri;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ul implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl b;

    public /* synthetic */ ul(wl wlVar, byte b) {
        this.a = b;
        this.b = wlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl wlVar = this.b;
        switch (b) {
            case 0:
                wlVar.a.unregisterReceiver(wlVar.d);
                break;
            case 1:
                wlVar.a();
                break;
            default:
                Uri uri = wl.g;
                wlVar.b();
                break;
        }
    }
}
