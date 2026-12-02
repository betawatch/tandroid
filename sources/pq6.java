// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class pq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ pq6(vhc vhcVar, Uri uri, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                vhcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                vhcVar.a(uri);
                break;
        }
    }
}
