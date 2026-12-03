// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class jr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ jr6(qic qicVar, Uri uri, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                qicVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                qicVar.a(uri);
                break;
        }
    }
}
