// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y6a b;

    public /* synthetic */ i6a(y6a y6aVar, byte b) {
        this.a = b;
        this.b = y6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                y6a y6aVar = this.b;
                q5a q5aVar = y6aVar.c0;
                File file = y6aVar.d0;
                if (q5aVar != null) {
                    try {
                        synchronized (q5aVar) {
                            q5aVar.y = true;
                            try {
                                q5aVar.g();
                            } finally {
                                q5aVar.y = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    z5h.c(q5aVar.a);
                }
                if (file != null) {
                    z5h.c(file);
                    return;
                }
                return;
            case 1:
                y6a y6aVar2 = this.b;
                if (y6aVar2.l0 == 3) {
                    y6aVar2.x();
                    return;
                }
                return;
            case 2:
                y6a y6aVar3 = this.b;
                int i = y6aVar3.l0;
                if (i == 2 || i == 6) {
                    y6aVar3.O = SystemClock.elapsedRealtime();
                    y6aVar3.o.b("recording started: retainedDurationMs=" + y6aVar3.N);
                    y6aVar3.F(3);
                    long j = ((long) y6aVar3.t) - y6aVar3.N;
                    if (j > 0 && !y6aVar3.I) {
                        y6aVar3.i.postDelayed(y6aVar3.f0, j);
                        return;
                    } else {
                        y6aVar3.I = false;
                        y6aVar3.x();
                        return;
                    }
                }
                return;
            default:
                y6a y6aVar4 = this.b;
                y6aVar4.J = false;
                y6aVar4.i0 = false;
                y6aVar4.o.b("recording segment stopped: state=" + de9.B(y6aVar4.l0) + ", retainedDurationMs=" + y6aVar4.N);
                if (y6aVar4.H) {
                    y6aVar4.H = false;
                    y6aVar4.m();
                    return;
                } else if (!y6aVar4.F) {
                    if (y6aVar4.l0 == 4) {
                        y6aVar4.f();
                        return;
                    }
                    return;
                } else {
                    y6aVar4.F = false;
                    y6aVar4.j.execute(new np7((Object) y6aVar4, (Object) y6aVar4.c0, y6aVar4.G, (Object) y6aVar4.b0, (byte) 13));
                    return;
                }
        }
    }
}
