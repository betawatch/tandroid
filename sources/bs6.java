// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class bs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mkc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ bs6(mkc mkcVar, Uri uri, byte b) {
        this.a = b;
        this.b = mkcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                mkcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mkcVar.a(uri);
                break;
        }
    }
}
