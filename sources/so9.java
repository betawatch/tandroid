// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class so9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya3 b;

    public /* synthetic */ so9(ya3 ya3Var, byte b) {
        this.a = b;
        this.b = ya3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        ya3 ya3Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) ya3Var.b;
                sVar.v0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                xc4.b(sb.toString());
                sVar.B();
                break;
            default:
                s sVar2 = (s) ya3Var.b;
                sVar2.w();
                sVar2.x(true);
                break;
        }
    }
}
