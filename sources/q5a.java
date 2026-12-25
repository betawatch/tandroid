// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class q5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f6a b;

    public /* synthetic */ q5a(f6a f6aVar, byte b) {
        this.a = b;
        this.b = f6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f6a f6aVar = this.b;
                y4a y4aVar = f6aVar.c0;
                File file = f6aVar.d0;
                if (y4aVar != null) {
                    try {
                        synchronized (y4aVar) {
                            y4aVar.y = true;
                            try {
                                y4aVar.g();
                            } finally {
                                y4aVar.y = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    hlf.c(y4aVar.a);
                }
                if (file != null) {
                    hlf.c(file);
                    return;
                }
                return;
            case 1:
                f6a f6aVar2 = this.b;
                if (f6aVar2.l0 == 3) {
                    f6aVar2.x();
                    return;
                }
                return;
            case 2:
                f6a f6aVar3 = this.b;
                int i = f6aVar3.l0;
                if (i == 2 || i == 6) {
                    f6aVar3.O = SystemClock.elapsedRealtime();
                    f6aVar3.o.b("recording started: retainedDurationMs=" + f6aVar3.N);
                    f6aVar3.F(3);
                    long j = ((long) f6aVar3.t) - f6aVar3.N;
                    if (j > 0 && !f6aVar3.I) {
                        f6aVar3.i.postDelayed(f6aVar3.f0, j);
                        return;
                    } else {
                        f6aVar3.I = false;
                        f6aVar3.x();
                        return;
                    }
                }
                return;
            default:
                f6a f6aVar4 = this.b;
                f6aVar4.J = false;
                f6aVar4.i0 = false;
                f6aVar4.o.b("recording segment stopped: state=" + hd9.B(f6aVar4.l0) + ", retainedDurationMs=" + f6aVar4.N);
                if (f6aVar4.H) {
                    f6aVar4.H = false;
                    f6aVar4.m();
                    return;
                } else if (!f6aVar4.F) {
                    if (f6aVar4.l0 == 4) {
                        f6aVar4.f();
                        return;
                    }
                    return;
                } else {
                    f6aVar4.F = false;
                    f6aVar4.j.execute(new fp7((Object) f6aVar4, (Object) f6aVar4.c0, f6aVar4.G, (Object) f6aVar4.b0, (byte) 13));
                    return;
                }
        }
    }
}
