// default package

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ou3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu3 b;

    public /* synthetic */ ou3(qu3 qu3Var, byte b) {
        this.a = b;
        this.b = qu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qu3 qu3Var = this.b;
                if (!qu3Var.i && !qu3Var.h) {
                    qu3Var.f.postDelayed(this, 700L);
                    if (!qu3Var.v && DictationLid.c != 0) {
                        int c = qu3Var.l.c();
                        if (c - qu3Var.y >= 16000) {
                            qu3Var.y = c;
                            qu3Var.v = true;
                            byte[] b = qu3Var.l.b(0, c);
                            DictationLid.a.execute(new tj3(b, new ow1(this, b, (byte) 17), (byte) 21));
                            break;
                        }
                    }
                }
                break;
            default:
                qu3 qu3Var2 = this.b;
                if (!qu3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - qu3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < qu3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    qu3Var2.d.g(Math.max(0.0f, Math.min(1.0f, sin)));
                    qu3Var2.f.postDelayed(this, 50L);
                    break;
                }
                break;
        }
    }
}
