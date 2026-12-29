// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ev2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ev2(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.lambda$onRequestNewServerIpAndPort$17(i2, i);
                break;
            case 1:
                ConnectionsManager.lambda$onConnectionStateChanged$14(i2, i);
                break;
            case 2:
                ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                break;
            case 3:
                ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                break;
            case 4:
                ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                break;
            case 5:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ex7.f(i2).k(ex7.o2, Integer.valueOf(i));
                break;
            default:
                ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                break;
        }
    }
}
