// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class kr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ kr6(yjf yjfVar, Uri uri, byte b) {
        this.a = b;
        this.b = yjfVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                yjfVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                yjfVar.a(uri);
                break;
        }
    }
}
