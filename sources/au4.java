// default package

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class au4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ au4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                du4 du4Var = (du4) obj;
                if (du4Var.G.get()) {
                    long j2 = du4Var.b;
                    if (j2 == 0) {
                        du4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = du4Var.a;
                        if (j3 >= 1000000000) {
                            du4Var.c = i;
                            du4Var.f = du4Var.e.getAndSet(0);
                            du4Var.a = 0;
                            du4Var.b = j;
                        } else {
                            du4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(du4Var.d);
                    break;
                }
                break;
            case 1:
                io6 io6Var = (io6) obj;
                io6Var.j = false;
                io6Var.e();
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            case 3:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                break;
            case 4:
                gva gvaVar = (gva) obj;
                Rect rect = gvaVar.m;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - gvaVar.h > 32 && !gvaVar.j && !rect.isEmpty()) {
                    gvaVar.h = currentTimeMillis;
                    gvaVar.j = true;
                    gvaVar.o.set(rect);
                    gvaVar.a.postRunnable(new fva(gvaVar, (gvaVar.d + 1) % 2, b2));
                }
                rect.set(0, 0, 0, 0);
                gvaVar.l = false;
                break;
            default:
                z zVar = (z) obj;
                zVar.J = false;
                long j4 = zVar.v;
                if (!zVar.A && j4 != 0 && zVar.o.compareAndSet(false, true)) {
                    boolean z = zVar.L && (zVar.r.getAndSet(false) || zVar.q.get());
                    boolean z2 = zVar.L && zVar.p.getAndSet(false);
                    if (z2) {
                        zVar.c0 = j;
                    }
                    zVar.Z = SystemClock.uptimeMillis();
                    if (!zVar.a0) {
                        zVar.a0 = true;
                        zVar.a.postDelayed(zVar.b0, 5000L);
                    }
                    zVar.c.j(j4, (j - zVar.m) / 1000000.0f, z2, z, zVar.n.getAndSet(false));
                    break;
                }
                break;
        }
    }
}
