// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ qq6(shc shcVar, Uri uri, byte b) {
        this.a = b;
        this.b = shcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                shcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                shcVar.a(uri);
                break;
        }
    }
}
