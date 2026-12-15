// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class adb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jdb b;

    public /* synthetic */ adb(jdb jdbVar, byte b) {
        this.a = b;
        this.b = jdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                nxb nxbVar = jdbVar.T;
                if (nxbVar != null) {
                    jdbVar.T = null;
                    jdbVar.removeView(nxbVar);
                    break;
                }
                break;
            default:
                hdb hdbVar = jdbVar.a0;
                if (hdbVar != null) {
                    if (hdbVar.r != null) {
                        MediaController.y().c(jdbVar.a0.r);
                        xf4.H(jdbVar.a).b(jdbVar.a0.b, false);
                        jdbVar.a0.getClass();
                    }
                    jdbVar.a0.a();
                    jdbVar.a0 = null;
                }
                jdbVar.e0.a();
                jdbVar.e0 = null;
                break;
        }
    }
}
