// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class uv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw9 b;

    public /* synthetic */ uv9(jw9 jw9Var, byte b) {
        this.a = b;
        this.b = jw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jw9 jw9Var = this.b;
                dv9 dv9Var = jw9Var.V;
                File file = jw9Var.W;
                if (dv9Var != null) {
                    try {
                        synchronized (dv9Var) {
                            dv9Var.x = true;
                            try {
                                dv9Var.g();
                            } finally {
                                dv9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    p6f.c(dv9Var.a);
                }
                if (file != null) {
                    p6f.c(file);
                    return;
                }
                return;
            case 1:
                jw9 jw9Var2 = this.b;
                if (jw9Var2.b0 == 3) {
                    jw9Var2.q();
                    return;
                }
                return;
            case 2:
                jw9 jw9Var3 = this.b;
                int i = jw9Var3.b0;
                if (i == 2 || i == 6) {
                    jw9Var3.K = SystemClock.elapsedRealtime();
                    jw9Var3.m.b("recording started: retainedDurationMs=" + jw9Var3.J);
                    jw9Var3.x(3);
                    long j = ((long) jw9Var3.r) - jw9Var3.J;
                    if (j > 0 && !jw9Var3.E) {
                        jw9Var3.i.postDelayed(jw9Var3.Y, j);
                        return;
                    } else {
                        jw9Var3.E = false;
                        jw9Var3.q();
                        return;
                    }
                }
                return;
            default:
                jw9 jw9Var4 = this.b;
                jw9Var4.F = false;
                jw9Var4.m.b("recording segment stopped: state=" + to9.A(jw9Var4.b0) + ", retainedDurationMs=" + jw9Var4.J);
                if (jw9Var4.D) {
                    jw9Var4.D = false;
                    jw9Var4.i();
                    return;
                }
                if (jw9Var4.B) {
                    jw9Var4.B = false;
                    jw9Var4.j.execute(new hg7((Object) jw9Var4, (Object) jw9Var4.V, jw9Var4.C, (Object) jw9Var4.U, (byte) 14));
                    return;
                }
                byte b = 4;
                if (jw9Var4.b0 == 4) {
                    try {
                        File d = jw9Var4.d("round_video_preview_");
                        jw9Var4.W = d;
                        jw9Var4.O = System.nanoTime();
                        jw9Var4.m.b("preview snapshot started: file=" + d.getName());
                        jw9Var4.j.execute(new et9(jw9Var4, jw9Var4.V, d, b));
                        return;
                    } catch (IOException e) {
                        jw9Var4.h(e);
                        return;
                    }
                }
                return;
        }
    }
}
