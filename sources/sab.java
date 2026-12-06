// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bbb b;

    public /* synthetic */ sab(bbb bbbVar, byte b) {
        this.a = b;
        this.b = bbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bbb bbbVar = this.b;
        switch (b) {
            case 0:
                avb avbVar = bbbVar.T;
                if (avbVar != null) {
                    bbbVar.T = null;
                    bbbVar.removeView(avbVar);
                    break;
                }
                break;
            default:
                zab zabVar = bbbVar.a0;
                if (zabVar != null) {
                    if (zabVar.r != null) {
                        MediaController.z().d(bbbVar.a0.r);
                        df4.H(bbbVar.a).b(bbbVar.a0.b, false);
                        bbbVar.a0.getClass();
                    }
                    bbbVar.a0.a();
                    bbbVar.a0 = null;
                }
                bbbVar.e0.a();
                bbbVar.e0 = null;
                break;
        }
    }
}
