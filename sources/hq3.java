// default package

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq3 b;

    public /* synthetic */ hq3(jq3 jq3Var, byte b) {
        this.a = b;
        this.b = jq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jq3 jq3Var = this.b;
                if (!jq3Var.i && !jq3Var.h) {
                    jq3Var.f.postDelayed(this, 700L);
                    if (!jq3Var.v && DictationLid.c != 0) {
                        int c = jq3Var.l.c();
                        if (c - jq3Var.y >= 16000) {
                            jq3Var.y = c;
                            jq3Var.v = true;
                            byte[] b = jq3Var.l.b(0, c);
                            DictationLid.a.execute(new aj3(b, new yy1(this, b, (byte) 14), (byte) 19));
                            break;
                        }
                    }
                }
                break;
            default:
                jq3 jq3Var2 = this.b;
                if (!jq3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - jq3Var2.K;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < jq3Var2.I) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    jq3Var2.d.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    jq3Var2.f.postDelayed(this, 50L);
                    break;
                }
                break;
        }
    }
}
