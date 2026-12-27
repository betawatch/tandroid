// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5a b;

    public /* synthetic */ j5a(y5a y5aVar, byte b) {
        this.a = b;
        this.b = y5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                y5a y5aVar = this.b;
                r4a r4aVar = y5aVar.c0;
                File file = y5aVar.d0;
                if (r4aVar != null) {
                    try {
                        synchronized (r4aVar) {
                            r4aVar.y = true;
                            try {
                                r4aVar.g();
                            } finally {
                                r4aVar.y = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    l4h.c(r4aVar.a);
                }
                if (file != null) {
                    l4h.c(file);
                    return;
                }
                return;
            case 1:
                y5a y5aVar2 = this.b;
                if (y5aVar2.l0 == 3) {
                    y5aVar2.x();
                    return;
                }
                return;
            case 2:
                y5a y5aVar3 = this.b;
                int i = y5aVar3.l0;
                if (i == 2 || i == 6) {
                    y5aVar3.O = SystemClock.elapsedRealtime();
                    y5aVar3.o.b("recording started: retainedDurationMs=" + y5aVar3.N);
                    y5aVar3.F(3);
                    long j = ((long) y5aVar3.t) - y5aVar3.N;
                    if (j > 0 && !y5aVar3.I) {
                        y5aVar3.i.postDelayed(y5aVar3.f0, j);
                        return;
                    } else {
                        y5aVar3.I = false;
                        y5aVar3.x();
                        return;
                    }
                }
                return;
            default:
                y5a y5aVar4 = this.b;
                y5aVar4.J = false;
                y5aVar4.i0 = false;
                y5aVar4.o.b("recording segment stopped: state=" + dd9.B(y5aVar4.l0) + ", retainedDurationMs=" + y5aVar4.N);
                if (y5aVar4.H) {
                    y5aVar4.H = false;
                    y5aVar4.m();
                    return;
                } else if (!y5aVar4.F) {
                    if (y5aVar4.l0 == 4) {
                        y5aVar4.f();
                        return;
                    }
                    return;
                } else {
                    y5aVar4.F = false;
                    y5aVar4.j.execute(new zo7((Object) y5aVar4, (Object) y5aVar4.c0, y5aVar4.G, (Object) y5aVar4.b0, (byte) 13));
                    return;
                }
        }
    }
}
