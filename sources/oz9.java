// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0a b;

    public /* synthetic */ oz9(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c0a c0aVar = this.b;
                xy9 xy9Var = c0aVar.V;
                File file = c0aVar.W;
                if (xy9Var != null) {
                    try {
                        synchronized (xy9Var) {
                            xy9Var.x = true;
                            try {
                                xy9Var.g();
                            } finally {
                                xy9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    qcf.c(xy9Var.a);
                }
                if (file != null) {
                    qcf.c(file);
                    return;
                }
                return;
            case 1:
                c0a c0aVar2 = this.b;
                if (c0aVar2.b0 == 3) {
                    c0aVar2.q();
                    return;
                }
                return;
            case 2:
                c0a c0aVar3 = this.b;
                int i = c0aVar3.b0;
                if (i == 2 || i == 6) {
                    c0aVar3.K = SystemClock.elapsedRealtime();
                    c0aVar3.m.b("recording started: retainedDurationMs=" + c0aVar3.J);
                    c0aVar3.x(3);
                    long j = ((long) c0aVar3.r) - c0aVar3.J;
                    if (j > 0 && !c0aVar3.E) {
                        c0aVar3.i.postDelayed(c0aVar3.Y, j);
                        return;
                    } else {
                        c0aVar3.E = false;
                        c0aVar3.q();
                        return;
                    }
                }
                return;
            default:
                c0a c0aVar4 = this.b;
                c0aVar4.F = false;
                c0aVar4.m.b("recording segment stopped: state=" + nu9.A(c0aVar4.b0) + ", retainedDurationMs=" + c0aVar4.J);
                if (c0aVar4.D) {
                    c0aVar4.D = false;
                    c0aVar4.i();
                    return;
                }
                if (c0aVar4.B) {
                    c0aVar4.B = false;
                    c0aVar4.j.execute(new sj7((Object) c0aVar4, (Object) c0aVar4.V, c0aVar4.C, (Object) c0aVar4.U, (byte) 13));
                    return;
                }
                if (c0aVar4.b0 == 4) {
                    try {
                        File d = c0aVar4.d("round_video_preview_");
                        c0aVar4.W = d;
                        c0aVar4.O = System.nanoTime();
                        c0aVar4.m.b("preview snapshot started: file=" + d.getName());
                        c0aVar4.j.execute(new za9(c0aVar4, c0aVar4.V, d, (byte) 13));
                        return;
                    } catch (IOException e) {
                        c0aVar4.h(e);
                        return;
                    }
                }
                return;
        }
    }
}
