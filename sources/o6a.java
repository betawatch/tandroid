// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk3 b;

    public /* synthetic */ o6a(hk3 hk3Var, byte b) {
        this.a = b;
        this.b = hk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        hk3 hk3Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) hk3Var.b;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                mk4.b(sb.toString());
                sVar.B();
                break;
            default:
                s sVar2 = (s) hk3Var.b;
                sVar2.w();
                sVar2.x(true);
                break;
        }
    }
}
