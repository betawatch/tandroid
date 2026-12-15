// default package

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ar3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr3 b;

    public /* synthetic */ ar3(cr3 cr3Var, byte b) {
        this.a = b;
        this.b = cr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cr3 cr3Var = this.b;
                if (!cr3Var.i && !cr3Var.h) {
                    cr3Var.f.postDelayed(this, 700L);
                    if (!cr3Var.v && DictationLid.c != 0) {
                        int c = cr3Var.l.c();
                        if (c - cr3Var.y >= 16000) {
                            cr3Var.y = c;
                            cr3Var.v = true;
                            byte[] b = cr3Var.l.b(0, c);
                            DictationLid.a.execute(new vj3(b, new ux1(this, b, (byte) 15), (byte) 18));
                            break;
                        }
                    }
                }
                break;
            default:
                cr3 cr3Var2 = this.b;
                if (!cr3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - cr3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < cr3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    cr3Var2.d.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    cr3Var2.f.postDelayed(this, 50L);
                    break;
                }
                break;
        }
    }
}
