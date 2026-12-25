// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class q07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ef c;

    public /* synthetic */ q07(ef efVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = efVar;
        this.b = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef efVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (!zArr[0]) {
                    efVar.show();
                    break;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                if (!zArr[0]) {
                    efVar.show();
                    break;
                }
                break;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    if (efVar.isShowing()) {
                        efVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 3:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                try {
                    if (efVar.isShowing()) {
                        efVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap5 = MediaController.N1;
                if (!zArr[0]) {
                    efVar.show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q07(boolean[] zArr, ef efVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = efVar;
    }
}
