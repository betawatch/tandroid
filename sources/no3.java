// default package

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class no3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po3 b;

    public /* synthetic */ no3(po3 po3Var, byte b) {
        this.a = b;
        this.b = po3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                po3 po3Var = this.b;
                if (!po3Var.h && !po3Var.g) {
                    po3Var.e.postDelayed(this, 700L);
                    if (!po3Var.r && DictationLid.c != 0) {
                        int c = po3Var.k.c();
                        if (c - po3Var.u >= 16000) {
                            po3Var.u = c;
                            po3Var.r = true;
                            byte[] b = po3Var.k.b(0, c);
                            DictationLid.a.execute(new ie3(b, new ux1(this, b, (byte) 14), (byte) 20));
                            break;
                        }
                    }
                }
                break;
            default:
                po3 po3Var2 = this.b;
                if (!po3Var2.h) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - po3Var2.D;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < po3Var2.B) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    po3Var2.c.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    po3Var2.e.postDelayed(this, 50L);
                    break;
                }
                break;
        }
    }
}
