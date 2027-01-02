// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class mo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp9 b;

    public /* synthetic */ mo9(bp9 bp9Var, byte b) {
        this.a = b;
        this.b = bp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bp9 bp9Var = this.b;
                vn9 vn9Var = bp9Var.c0;
                File file = bp9Var.d0;
                if (vn9Var != null) {
                    try {
                        synchronized (vn9Var) {
                            vn9Var.y = true;
                            try {
                                vn9Var.g();
                            } finally {
                                vn9Var.y = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    t8i.c(vn9Var.a);
                }
                if (file != null) {
                    t8i.c(file);
                    return;
                }
                return;
            case 1:
                bp9 bp9Var2 = this.b;
                if (bp9Var2.l0 == 3) {
                    bp9Var2.x();
                    return;
                }
                return;
            case 2:
                bp9 bp9Var3 = this.b;
                int i = bp9Var3.l0;
                if (i == 2 || i == 6) {
                    bp9Var3.O = SystemClock.elapsedRealtime();
                    bp9Var3.o.b("recording started: retainedDurationMs=" + bp9Var3.N);
                    bp9Var3.F(3);
                    long j = ((long) bp9Var3.t) - bp9Var3.N;
                    if (j > 0 && !bp9Var3.I) {
                        bp9Var3.i.postDelayed(bp9Var3.f0, j);
                        return;
                    } else {
                        bp9Var3.I = false;
                        bp9Var3.x();
                        return;
                    }
                }
                return;
            default:
                bp9 bp9Var4 = this.b;
                bp9Var4.J = false;
                bp9Var4.i0 = false;
                bp9Var4.o.b("recording segment stopped: state=" + s98.A(bp9Var4.l0) + ", retainedDurationMs=" + bp9Var4.N);
                if (bp9Var4.H) {
                    bp9Var4.H = false;
                    bp9Var4.m();
                    return;
                } else if (!bp9Var4.F) {
                    if (bp9Var4.l0 == 4) {
                        bp9Var4.f();
                        return;
                    }
                    return;
                } else {
                    bp9Var4.F = false;
                    bp9Var4.j.execute(new uc7((Object) bp9Var4, (Object) bp9Var4.c0, bp9Var4.G, (Object) bp9Var4.b0, (byte) 13));
                    return;
                }
        }
    }
}
