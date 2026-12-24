// default package

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr3 b;

    public /* synthetic */ dr3(fr3 fr3Var, byte b) {
        this.a = b;
        this.b = fr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fr3 fr3Var = this.b;
                if (!fr3Var.i && !fr3Var.h) {
                    fr3Var.f.postDelayed(this, 700L);
                    if (!fr3Var.v && DictationLid.c != 0) {
                        int c = fr3Var.l.c();
                        if (c - fr3Var.y >= 16000) {
                            fr3Var.y = c;
                            fr3Var.v = true;
                            byte[] b = fr3Var.l.b(0, c);
                            DictationLid.a.execute(new uj3(b, new nx1(this, b, (byte) 16), (byte) 18));
                            break;
                        }
                    }
                }
                break;
            default:
                fr3 fr3Var2 = this.b;
                if (!fr3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - fr3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < fr3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    fr3Var2.d.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    fr3Var2.f.postDelayed(this, 50L);
                    break;
                }
                break;
        }
    }
}
