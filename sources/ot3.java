// default package

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ot3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt3 b;

    public /* synthetic */ ot3(qt3 qt3Var, byte b) {
        this.a = b;
        this.b = qt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qt3 qt3Var = this.b;
                if (!qt3Var.i && !qt3Var.h) {
                    qt3Var.f.postDelayed(this, 700L);
                    if (!qt3Var.v && DictationLid.c != 0) {
                        int c = qt3Var.l.c();
                        if (c - qt3Var.y >= 16000) {
                            qt3Var.y = c;
                            qt3Var.v = true;
                            byte[] b = qt3Var.l.b(0, c);
                            DictationLid.a.execute(new gj3(b, new py1(this, b, (byte) 15), (byte) 20));
                            break;
                        }
                    }
                }
                break;
            default:
                qt3 qt3Var2 = this.b;
                if (!qt3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - qt3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < qt3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    qt3Var2.d.g(Math.max(0.0f, Math.min(1.0f, sin)));
                    qt3Var2.f.postDelayed(this, 50L);
                    break;
                }
                break;
        }
    }
}
