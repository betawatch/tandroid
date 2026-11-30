// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ id c;

    public /* synthetic */ qp6(id idVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = idVar;
        this.b = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean[] zArr = this.b;
        id idVar = this.c;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (!zArr[0]) {
                    idVar.show();
                    break;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                if (!zArr[0]) {
                    idVar.show();
                    break;
                }
                break;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                try {
                    if (idVar.isShowing()) {
                        idVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                try {
                    if (idVar.isShowing()) {
                        idVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
        }
    }

    public /* synthetic */ qp6(boolean[] zArr, id idVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = idVar;
    }
}
