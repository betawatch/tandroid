// default package

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu3 b;

    public /* synthetic */ tu3(vu3 vu3Var, byte b) {
        this.a = b;
        this.b = vu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                vu3 vu3Var = this.b;
                if (!vu3Var.i && !vu3Var.h) {
                    vu3Var.f.postDelayed(this, 700L);
                    if (!vu3Var.v && DictationLid.c != 0) {
                        int c = vu3Var.l.c();
                        if (c - vu3Var.y >= 16000) {
                            vu3Var.y = c;
                            vu3Var.v = true;
                            byte[] b = vu3Var.l.b(0, c);
                            DictationLid.a.execute(new bk3(b, new uw1(this, b, (byte) 17), (byte) 21));
                            break;
                        }
                    }
                }
                break;
            default:
                vu3 vu3Var2 = this.b;
                if (!vu3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - vu3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < vu3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    vu3Var2.d.g(Math.max(0.0f, Math.min(1.0f, sin)));
                    vu3Var2.f.postDelayed(this, 50L);
                    break;
                }
                break;
        }
    }
}
