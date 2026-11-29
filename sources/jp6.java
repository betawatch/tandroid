// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class jp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ jp6(rfc rfcVar, Uri uri, byte b) {
        this.a = b;
        this.b = rfcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                rfcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                rfcVar.a(uri);
                break;
        }
    }
}
