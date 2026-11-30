// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a6b b;

    public /* synthetic */ r5b(a6b a6bVar, byte b) {
        this.a = b;
        this.b = a6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a6b a6bVar = this.b;
        switch (b) {
            case 0:
                xpb xpbVar = a6bVar.T;
                if (xpbVar != null) {
                    a6bVar.T = null;
                    a6bVar.removeView(xpbVar);
                    break;
                }
                break;
            default:
                y5b y5bVar = a6bVar.a0;
                if (y5bVar != null) {
                    if (y5bVar.r != null) {
                        MediaController.z().d(a6bVar.a0.r);
                        tc4.H(a6bVar.a).b(a6bVar.a0.b, false);
                        a6bVar.a0.getClass();
                    }
                    a6bVar.a0.a();
                    a6bVar.a0 = null;
                }
                a6bVar.e0.a();
                a6bVar.e0 = null;
                break;
        }
    }
}
