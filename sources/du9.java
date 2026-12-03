// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class du9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su9 b;

    public /* synthetic */ du9(su9 su9Var, byte b) {
        this.a = b;
        this.b = su9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 3;
        switch (this.a) {
            case 0:
                su9 su9Var = this.b;
                mt9 mt9Var = su9Var.V;
                File file = su9Var.W;
                if (mt9Var != null) {
                    try {
                        synchronized (mt9Var) {
                            mt9Var.x = true;
                            try {
                                mt9Var.g();
                            } finally {
                                mt9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    r4f.c(mt9Var.a);
                }
                if (file != null) {
                    r4f.c(file);
                    return;
                }
                return;
            case 1:
                su9 su9Var2 = this.b;
                if (su9Var2.b0 == 3) {
                    su9Var2.q();
                    return;
                }
                return;
            case 2:
                su9 su9Var3 = this.b;
                int i = su9Var3.b0;
                if (i == 2 || i == 6) {
                    su9Var3.K = SystemClock.elapsedRealtime();
                    su9Var3.m.b("recording started: retainedDurationMs=" + su9Var3.J);
                    su9Var3.x(3);
                    long j = ((long) su9Var3.r) - su9Var3.J;
                    if (j > 0 && !su9Var3.E) {
                        su9Var3.i.postDelayed(su9Var3.Y, j);
                        return;
                    } else {
                        su9Var3.E = false;
                        su9Var3.q();
                        return;
                    }
                }
                return;
            default:
                su9 su9Var4 = this.b;
                su9Var4.F = false;
                su9Var4.m.b("recording segment stopped: state=" + cn9.A(su9Var4.b0) + ", retainedDurationMs=" + su9Var4.J);
                if (su9Var4.D) {
                    su9Var4.D = false;
                    su9Var4.i();
                    return;
                }
                if (su9Var4.B) {
                    su9Var4.B = false;
                    su9Var4.j.execute(new pf7((Object) su9Var4, (Object) su9Var4.V, su9Var4.C, (Object) su9Var4.U, (byte) 12));
                    return;
                }
                if (su9Var4.b0 == 4) {
                    try {
                        File d = su9Var4.d("round_video_preview_");
                        su9Var4.W = d;
                        su9Var4.O = System.nanoTime();
                        su9Var4.m.b("preview snapshot started: file=" + d.getName());
                        su9Var4.j.execute(new hs9(su9Var4, su9Var4.V, d, b));
                        return;
                    } catch (IOException e) {
                        su9Var4.h(e);
                        return;
                    }
                }
                return;
        }
    }
}
