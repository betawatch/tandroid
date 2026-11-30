// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class er9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr9 b;

    public /* synthetic */ er9(tr9 tr9Var, byte b) {
        this.a = b;
        this.b = tr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 3;
        switch (this.a) {
            case 0:
                tr9 tr9Var = this.b;
                lq9 lq9Var = tr9Var.V;
                File file = tr9Var.W;
                if (lq9Var != null) {
                    try {
                        synchronized (lq9Var) {
                            lq9Var.x = true;
                            try {
                                lq9Var.g();
                            } finally {
                                lq9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    u0f.c(lq9Var.a);
                }
                if (file != null) {
                    u0f.c(file);
                    return;
                }
                return;
            case 1:
                tr9 tr9Var2 = this.b;
                if (tr9Var2.b0 == 3) {
                    tr9Var2.q();
                    return;
                }
                return;
            case 2:
                tr9 tr9Var3 = this.b;
                int i = tr9Var3.b0;
                if (i == 2 || i == 6) {
                    tr9Var3.K = SystemClock.elapsedRealtime();
                    tr9Var3.m.b("recording started: retainedDurationMs=" + tr9Var3.J);
                    tr9Var3.x(3);
                    long j = ((long) tr9Var3.r) - tr9Var3.J;
                    if (j > 0 && !tr9Var3.E) {
                        tr9Var3.i.postDelayed(tr9Var3.Y, j);
                        return;
                    } else {
                        tr9Var3.E = false;
                        tr9Var3.q();
                        return;
                    }
                }
                return;
            default:
                tr9 tr9Var4 = this.b;
                tr9Var4.F = false;
                tr9Var4.m.b("recording segment stopped: state=" + ck9.A(tr9Var4.b0) + ", retainedDurationMs=" + tr9Var4.J);
                if (tr9Var4.D) {
                    tr9Var4.D = false;
                    tr9Var4.i();
                    return;
                }
                if (tr9Var4.B) {
                    tr9Var4.B = false;
                    tr9Var4.j.execute(new tc7((Object) tr9Var4, (Object) tr9Var4.V, tr9Var4.C, (Object) tr9Var4.U, (byte) 12));
                    return;
                }
                if (tr9Var4.b0 == 4) {
                    try {
                        File d = tr9Var4.d("round_video_preview_");
                        tr9Var4.W = d;
                        tr9Var4.O = System.nanoTime();
                        tr9Var4.m.b("preview snapshot started: file=" + d.getName());
                        tr9Var4.j.execute(new hp9(tr9Var4, tr9Var4.V, d, b));
                        return;
                    } catch (IOException e) {
                        tr9Var4.h(e);
                        return;
                    }
                }
                return;
        }
    }
}
