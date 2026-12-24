// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class bv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ bv6(cqc cqcVar, Uri uri, byte b) {
        this.a = b;
        this.b = cqcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                cqcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                cqcVar.a(uri);
                break;
        }
    }
}
