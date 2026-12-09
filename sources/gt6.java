// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ glc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ gt6(glc glcVar, Uri uri, byte b) {
        this.a = b;
        this.b = glcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                glcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                glcVar.a(uri);
                break;
        }
    }
}
