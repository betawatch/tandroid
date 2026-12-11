// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class gw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww9 b;

    public /* synthetic */ gw9(ww9 ww9Var, byte b) {
        this.a = b;
        this.b = ww9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ww9 ww9Var = this.b;
                pv9 pv9Var = ww9Var.V;
                File file = ww9Var.W;
                if (pv9Var != null) {
                    try {
                        synchronized (pv9Var) {
                            pv9Var.x = true;
                            try {
                                pv9Var.g();
                            } finally {
                                pv9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    b7f.c(pv9Var.a);
                }
                if (file != null) {
                    b7f.c(file);
                    return;
                }
                return;
            case 1:
                ww9 ww9Var2 = this.b;
                if (ww9Var2.b0 == 3) {
                    ww9Var2.q();
                    return;
                }
                return;
            case 2:
                ww9 ww9Var3 = this.b;
                int i = ww9Var3.b0;
                if (i == 2 || i == 6) {
                    ww9Var3.K = SystemClock.elapsedRealtime();
                    ww9Var3.m.b("recording started: retainedDurationMs=" + ww9Var3.J);
                    ww9Var3.x(3);
                    long j = ((long) ww9Var3.r) - ww9Var3.J;
                    if (j > 0 && !ww9Var3.E) {
                        ww9Var3.i.postDelayed(ww9Var3.Y, j);
                        return;
                    } else {
                        ww9Var3.E = false;
                        ww9Var3.q();
                        return;
                    }
                }
                return;
            default:
                ww9 ww9Var4 = this.b;
                ww9Var4.F = false;
                ww9Var4.m.b("recording segment stopped: state=" + gp9.A(ww9Var4.b0) + ", retainedDurationMs=" + ww9Var4.J);
                if (ww9Var4.D) {
                    ww9Var4.D = false;
                    ww9Var4.i();
                    return;
                }
                if (ww9Var4.B) {
                    ww9Var4.B = false;
                    ww9Var4.j.execute(new nh7((Object) ww9Var4, (Object) ww9Var4.V, ww9Var4.C, (Object) ww9Var4.U, (byte) 13));
                    return;
                }
                if (ww9Var4.b0 == 4) {
                    try {
                        File d = ww9Var4.d("round_video_preview_");
                        ww9Var4.W = d;
                        ww9Var4.O = System.nanoTime();
                        ww9Var4.m.b("preview snapshot started: file=" + d.getName());
                        ww9Var4.j.execute(new ep9((Object) ww9Var4, (Object) ww9Var4.V, (Object) d, (byte) 5));
                        return;
                    } catch (IOException e) {
                        ww9Var4.h(e);
                        return;
                    }
                }
                return;
        }
    }
}
