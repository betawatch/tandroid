// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class u5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e6b b;

    public /* synthetic */ u5b(e6b e6bVar, byte b) {
        this.a = b;
        this.b = e6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e6b e6bVar = this.b;
        switch (b) {
            case 0:
                jue jueVar = e6bVar.W;
                if (jueVar != null) {
                    e6bVar.W = null;
                    e6bVar.removeView(jueVar);
                    break;
                }
                break;
            default:
                c6b c6bVar = e6bVar.d0;
                if (c6bVar != null) {
                    if (c6bVar.r != null) {
                        MediaController.x().c(e6bVar.d0.r);
                        le4.I(e6bVar.a).b(e6bVar.d0.b, false);
                        e6bVar.d0.getClass();
                    }
                    e6bVar.d0.a();
                    e6bVar.d0 = null;
                }
                e6bVar.h0.a();
                e6bVar.h0 = null;
                break;
        }
    }
}
