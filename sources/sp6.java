// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ sp6(ngc ngcVar, Uri uri, byte b) {
        this.a = b;
        this.b = ngcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                ngcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                ngcVar.a(uri);
                break;
        }
    }
}
