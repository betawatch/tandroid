// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class g17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ g17(kyc kycVar, Uri uri, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                kycVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                kycVar.a(uri);
                break;
        }
    }
}
