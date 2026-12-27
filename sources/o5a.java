// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;

    public /* synthetic */ o5a(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) gk3Var.b;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                lk4.b(sb.toString());
                sVar.B();
                break;
            default:
                s sVar2 = (s) gk3Var.b;
                sVar2.w();
                sVar2.x(true);
                break;
        }
    }
}
