// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ bu6(d8f d8fVar, Uri uri, byte b) {
        this.a = b;
        this.b = d8fVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                d8fVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                d8fVar.a(uri);
                break;
        }
    }
}
