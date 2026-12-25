// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class r07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ r07(cxc cxcVar, Uri uri, byte b) {
        this.a = b;
        this.b = cxcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                cxcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                cxcVar.a(uri);
                break;
        }
    }
}
