// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kmb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ umb b;

    public /* synthetic */ kmb(umb umbVar, byte b) {
        this.a = b;
        this.b = umbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        umb umbVar = this.b;
        switch (b) {
            case 0:
                xqd xqdVar = umbVar.W;
                if (xqdVar != null) {
                    umbVar.W = null;
                    umbVar.removeView(xqdVar);
                    break;
                }
                break;
            default:
                smb smbVar = umbVar.d0;
                if (smbVar != null) {
                    if (smbVar.r != null) {
                        MediaController.x().c(umbVar.d0.r);
                        hk4.I(umbVar.a).b(umbVar.d0.b, false);
                        umbVar.d0.getClass();
                    }
                    umbVar.d0.a();
                    umbVar.d0 = null;
                }
                umbVar.h0.a();
                umbVar.h0 = null;
                break;
        }
    }
}
