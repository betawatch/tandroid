// default package

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so3 b;

    public /* synthetic */ qo3(so3 so3Var, byte b) {
        this.a = b;
        this.b = so3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                so3 so3Var = this.b;
                if (!so3Var.i && !so3Var.h) {
                    so3Var.f.postDelayed(this, 700L);
                    if (!so3Var.v && DictationLid.c != 0) {
                        int c = so3Var.l.c();
                        if (c - so3Var.y >= 16000) {
                            so3Var.y = c;
                            so3Var.v = true;
                            byte[] b = so3Var.l.b(0, c);
                            DictationLid.a.execute(new fe3(b, new aw1(this, b, (byte) 16), (byte) 21));
                            break;
                        }
                    }
                }
                break;
            default:
                so3 so3Var2 = this.b;
                if (!so3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - so3Var2.M;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < so3Var2.K) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    so3Var2.d.h(Math.max(0.0f, Math.min(1.0f, sin)));
                    so3Var2.f.postDelayed(this, 50L);
                    break;
                }
                break;
        }
    }
}
