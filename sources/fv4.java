// default package

import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fv4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fv4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                iv4 iv4Var = (iv4) obj;
                if (iv4Var.G.get()) {
                    long j2 = iv4Var.b;
                    if (j2 == 0) {
                        iv4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = iv4Var.a;
                        if (j3 >= 1000000000) {
                            iv4Var.c = i;
                            iv4Var.f = iv4Var.e.getAndSet(0);
                            iv4Var.a = 0;
                            iv4Var.b = j;
                        } else {
                            iv4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(iv4Var.d);
                    break;
                }
                break;
            case 1:
                ar6 ar6Var = (ar6) obj;
                ar6Var.j = false;
                ar6Var.e();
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
