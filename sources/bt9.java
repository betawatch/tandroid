// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh3 b;

    public /* synthetic */ bt9(lh3 lh3Var, byte b) {
        this.a = b;
        this.b = lh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        lh3 lh3Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) lh3Var.b;
                sVar.v0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                qe4.b(sb.toString());
                sVar.B();
                break;
            default:
                s sVar2 = (s) lh3Var.b;
                sVar2.w();
                sVar2.x(true);
                break;
        }
    }
}
