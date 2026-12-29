// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class hv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ hv6(ubf ubfVar, Uri uri, byte b) {
        this.a = b;
        this.b = ubfVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ubfVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                ubfVar.a(uri);
                break;
        }
    }
}
