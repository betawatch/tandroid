// default package

import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ru4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ru4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                uu4 uu4Var = (uu4) obj;
                if (uu4Var.G.get()) {
                    long j2 = uu4Var.b;
                    if (j2 == 0) {
                        uu4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = uu4Var.a;
                        if (j3 >= 1000000000) {
                            uu4Var.c = i;
                            uu4Var.f = uu4Var.e.getAndSet(0);
                            uu4Var.a = 0;
                            uu4Var.b = j;
                        } else {
                            uu4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(uu4Var.d);
                    break;
                }
                break;
            case 1:
                gq6 gq6Var = (gq6) obj;
                gq6Var.j = false;
                gq6Var.e();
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
