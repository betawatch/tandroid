// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn4 b;

    public /* synthetic */ h5a(kn4 kn4Var, byte b) {
        this.a = b;
        this.b = kn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        kn4 kn4Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) kn4Var.a;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                pj4.b(sb.toString());
                sVar.A();
                break;
            default:
                s sVar2 = (s) kn4Var.a;
                sVar2.w();
                sVar2.x(true);
                break;
        }
    }
}
