// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ l07(ege egeVar, Uri uri, byte b) {
        this.a = b;
        this.b = egeVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        ege egeVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                egeVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                egeVar.a(uri);
                break;
        }
    }
}
