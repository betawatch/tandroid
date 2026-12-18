// default package

import android.net.Uri;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class uk implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk b;

    public /* synthetic */ uk(wk wkVar, byte b) {
        this.a = b;
        this.b = wkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wk wkVar = this.b;
        switch (b) {
            case 0:
                wkVar.a.unregisterReceiver(wkVar.d);
                break;
            case 1:
                wkVar.a();
                break;
            default:
                Uri uri = wk.g;
                wkVar.b();
                break;
        }
    }
}
