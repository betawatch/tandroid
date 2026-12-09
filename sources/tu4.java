// default package

import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tu4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wu4 wu4Var = (wu4) obj;
                if (wu4Var.G.get()) {
                    long j2 = wu4Var.b;
                    if (j2 == 0) {
                        wu4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = wu4Var.a;
                        if (j3 >= 1000000000) {
                            wu4Var.c = i;
                            wu4Var.f = wu4Var.e.getAndSet(0);
                            wu4Var.a = 0;
                            wu4Var.b = j;
                        } else {
                            wu4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(wu4Var.d);
                    break;
                }
                break;
            case 1:
                hq6 hq6Var = (hq6) obj;
                hq6Var.j = false;
                hq6Var.e();
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            case 3:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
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
