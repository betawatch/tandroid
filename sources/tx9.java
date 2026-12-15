// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy9 b;

    public /* synthetic */ tx9(iy9 iy9Var, byte b) {
        this.a = b;
        this.b = iy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                iy9 iy9Var = this.b;
                cx9 cx9Var = iy9Var.V;
                File file = iy9Var.W;
                if (cx9Var != null) {
                    try {
                        synchronized (cx9Var) {
                            cx9Var.x = true;
                            try {
                                cx9Var.g();
                            } finally {
                                cx9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    l9f.c(cx9Var.a);
                }
                if (file != null) {
                    l9f.c(file);
                    return;
                }
                return;
            case 1:
                iy9 iy9Var2 = this.b;
                if (iy9Var2.b0 == 3) {
                    iy9Var2.q();
                    return;
                }
                return;
            case 2:
                iy9 iy9Var3 = this.b;
                int i = iy9Var3.b0;
                if (i == 2 || i == 6) {
                    iy9Var3.K = SystemClock.elapsedRealtime();
                    iy9Var3.m.b("recording started: retainedDurationMs=" + iy9Var3.J);
                    iy9Var3.x(3);
                    long j = ((long) iy9Var3.r) - iy9Var3.J;
                    if (j > 0 && !iy9Var3.E) {
                        iy9Var3.i.postDelayed(iy9Var3.Y, j);
                        return;
                    } else {
                        iy9Var3.E = false;
                        iy9Var3.q();
                        return;
                    }
                }
                return;
            default:
                iy9 iy9Var4 = this.b;
                iy9Var4.F = false;
                iy9Var4.m.b("recording segment stopped: state=" + ss9.A(iy9Var4.b0) + ", retainedDurationMs=" + iy9Var4.J);
                if (iy9Var4.D) {
                    iy9Var4.D = false;
                    iy9Var4.i();
                    return;
                }
                if (iy9Var4.B) {
                    iy9Var4.B = false;
                    iy9Var4.j.execute(new qi7((Object) iy9Var4, (Object) iy9Var4.V, iy9Var4.C, (Object) iy9Var4.U, (byte) 13));
                    return;
                }
                if (iy9Var4.b0 == 4) {
                    try {
                        File d = iy9Var4.d("round_video_preview_");
                        iy9Var4.W = d;
                        iy9Var4.O = System.nanoTime();
                        iy9Var4.m.b("preview snapshot started: file=" + d.getName());
                        iy9Var4.j.execute(new hq9((Object) iy9Var4, (Object) iy9Var4.V, (Object) d, (byte) 7));
                        return;
                    } catch (IOException e) {
                        iy9Var4.h(e);
                        return;
                    }
                }
                return;
        }
    }
}
