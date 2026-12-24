// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class r6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7a b;

    public /* synthetic */ r6a(f7a f7aVar, byte b) {
        this.a = b;
        this.b = f7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f7a f7aVar = this.b;
                z5a z5aVar = f7aVar.c0;
                File file = f7aVar.d0;
                if (z5aVar != null) {
                    try {
                        synchronized (z5aVar) {
                            z5aVar.y = true;
                            try {
                                z5aVar.g();
                            } finally {
                                z5aVar.y = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    pmf.c(z5aVar.a);
                }
                if (file != null) {
                    pmf.c(file);
                    return;
                }
                return;
            case 1:
                f7a f7aVar2 = this.b;
                if (f7aVar2.k0 == 3) {
                    f7aVar2.w();
                    return;
                }
                return;
            case 2:
                f7a f7aVar3 = this.b;
                int i = f7aVar3.k0;
                if (i == 2 || i == 6) {
                    f7aVar3.O = SystemClock.elapsedRealtime();
                    f7aVar3.o.b("recording started: retainedDurationMs=" + f7aVar3.N);
                    f7aVar3.D(3);
                    long j = ((long) f7aVar3.t) - f7aVar3.N;
                    if (j > 0 && !f7aVar3.I) {
                        f7aVar3.i.postDelayed(f7aVar3.f0, j);
                        return;
                    } else {
                        f7aVar3.I = false;
                        f7aVar3.w();
                        return;
                    }
                }
                return;
            default:
                f7a f7aVar4 = this.b;
                f7aVar4.J = false;
                f7aVar4.o.b("recording segment stopped: state=" + dg9.B(f7aVar4.k0) + ", retainedDurationMs=" + f7aVar4.N);
                if (f7aVar4.H) {
                    f7aVar4.H = false;
                    f7aVar4.l();
                    return;
                }
                if (f7aVar4.F) {
                    f7aVar4.F = false;
                    f7aVar4.j.execute(new sp7((Object) f7aVar4, (Object) f7aVar4.c0, f7aVar4.G, (Object) f7aVar4.b0, (byte) 13));
                    return;
                }
                if (f7aVar4.k0 == 4) {
                    try {
                        File f = f7aVar4.f("round_video_preview_");
                        f7aVar4.d0 = f;
                        f7aVar4.V = System.nanoTime();
                        f7aVar4.o.b("preview snapshot started: file=" + f.getName());
                        f7aVar4.j.execute(new dd9(f7aVar4, f7aVar4.c0, f, (byte) 15));
                        return;
                    } catch (IOException e) {
                        f7aVar4.k(e);
                        return;
                    }
                }
                return;
        }
    }
}
