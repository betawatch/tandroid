// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class nx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy9 b;

    public /* synthetic */ nx9(cy9 cy9Var, byte b) {
        this.a = b;
        this.b = cy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cy9 cy9Var = this.b;
                ww9 ww9Var = cy9Var.V;
                File file = cy9Var.W;
                if (ww9Var != null) {
                    try {
                        synchronized (ww9Var) {
                            ww9Var.x = true;
                            try {
                                ww9Var.g();
                            } finally {
                                ww9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    x8f.c(ww9Var.a);
                }
                if (file != null) {
                    x8f.c(file);
                    return;
                }
                return;
            case 1:
                cy9 cy9Var2 = this.b;
                if (cy9Var2.b0 == 3) {
                    cy9Var2.q();
                    return;
                }
                return;
            case 2:
                cy9 cy9Var3 = this.b;
                int i = cy9Var3.b0;
                if (i == 2 || i == 6) {
                    cy9Var3.K = SystemClock.elapsedRealtime();
                    cy9Var3.m.b("recording started: retainedDurationMs=" + cy9Var3.J);
                    cy9Var3.x(3);
                    long j = ((long) cy9Var3.r) - cy9Var3.J;
                    if (j > 0 && !cy9Var3.E) {
                        cy9Var3.i.postDelayed(cy9Var3.Y, j);
                        return;
                    } else {
                        cy9Var3.E = false;
                        cy9Var3.q();
                        return;
                    }
                }
                return;
            default:
                cy9 cy9Var4 = this.b;
                cy9Var4.F = false;
                cy9Var4.m.b("recording segment stopped: state=" + ms9.A(cy9Var4.b0) + ", retainedDurationMs=" + cy9Var4.J);
                if (cy9Var4.D) {
                    cy9Var4.D = false;
                    cy9Var4.i();
                    return;
                }
                if (cy9Var4.B) {
                    cy9Var4.B = false;
                    cy9Var4.j.execute(new ki7((Object) cy9Var4, (Object) cy9Var4.V, cy9Var4.C, (Object) cy9Var4.U, (byte) 13));
                    return;
                }
                if (cy9Var4.b0 == 4) {
                    try {
                        File d = cy9Var4.d("round_video_preview_");
                        cy9Var4.W = d;
                        cy9Var4.O = System.nanoTime();
                        cy9Var4.m.b("preview snapshot started: file=" + d.getName());
                        cy9Var4.j.execute(new aq9((Object) cy9Var4, (Object) cy9Var4.V, (Object) d, (byte) 7));
                        return;
                    } catch (IOException e) {
                        cy9Var4.h(e);
                        return;
                    }
                }
                return;
        }
    }
}
