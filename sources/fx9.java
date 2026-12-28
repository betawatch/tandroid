// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk4 b;

    public /* synthetic */ fx9(mk4 mk4Var, byte b) {
        this.a = b;
        this.b = mk4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        mk4 mk4Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) mk4Var.a;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                tg4.b(sb.toString());
                sVar.B();
                break;
            default:
                s sVar2 = (s) mk4Var.a;
                sVar2.w();
                sVar2.x(true);
                break;
        }
    }
}
