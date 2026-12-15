// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class au6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ au6(cnc cncVar, Uri uri, byte b) {
        this.a = b;
        this.b = cncVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                cncVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                cncVar.a(uri);
                break;
        }
    }
}
