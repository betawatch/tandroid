// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu9 b;

    public /* synthetic */ eu9(tu9 tu9Var, byte b) {
        this.a = b;
        this.b = tu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 3;
        switch (this.a) {
            case 0:
                tu9 tu9Var = this.b;
                nt9 nt9Var = tu9Var.V;
                File file = tu9Var.W;
                if (nt9Var != null) {
                    try {
                        synchronized (nt9Var) {
                            nt9Var.x = true;
                            try {
                                nt9Var.g();
                            } finally {
                                nt9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    s4f.c(nt9Var.a);
                }
                if (file != null) {
                    s4f.c(file);
                    return;
                }
                return;
            case 1:
                tu9 tu9Var2 = this.b;
                if (tu9Var2.b0 == 3) {
                    tu9Var2.q();
                    return;
                }
                return;
            case 2:
                tu9 tu9Var3 = this.b;
                int i = tu9Var3.b0;
                if (i == 2 || i == 6) {
                    tu9Var3.K = SystemClock.elapsedRealtime();
                    tu9Var3.m.b("recording started: retainedDurationMs=" + tu9Var3.J);
                    tu9Var3.x(3);
                    long j = ((long) tu9Var3.r) - tu9Var3.J;
                    if (j > 0 && !tu9Var3.E) {
                        tu9Var3.i.postDelayed(tu9Var3.Y, j);
                        return;
                    } else {
                        tu9Var3.E = false;
                        tu9Var3.q();
                        return;
                    }
                }
                return;
            default:
                tu9 tu9Var4 = this.b;
                tu9Var4.F = false;
                tu9Var4.m.b("recording segment stopped: state=" + dn9.A(tu9Var4.b0) + ", retainedDurationMs=" + tu9Var4.J);
                if (tu9Var4.D) {
                    tu9Var4.D = false;
                    tu9Var4.i();
                    return;
                }
                if (tu9Var4.B) {
                    tu9Var4.B = false;
                    tu9Var4.j.execute(new qf7((Object) tu9Var4, (Object) tu9Var4.V, tu9Var4.C, (Object) tu9Var4.U, (byte) 12));
                    return;
                }
                if (tu9Var4.b0 == 4) {
                    try {
                        File d = tu9Var4.d("round_video_preview_");
                        tu9Var4.W = d;
                        tu9Var4.O = System.nanoTime();
                        tu9Var4.m.b("preview snapshot started: file=" + d.getName());
                        tu9Var4.j.execute(new is9(tu9Var4, tu9Var4.V, d, b));
                        return;
                    } catch (IOException e) {
                        tu9Var4.h(e);
                        return;
                    }
                }
                return;
        }
    }
}
