// default package

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g12 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c12 c12Var = ((l) obj).n1.R3;
                Objects.requireNonNull(c12Var);
                cm.f3(new fq1(c12Var, (byte) 17));
                break;
            case 1:
                oz4 oz4Var = (oz4) obj;
                if (oz4Var.J.get()) {
                    long j2 = oz4Var.b;
                    if (j2 == 0) {
                        oz4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = oz4Var.a;
                        if (j3 >= 1000000000) {
                            oz4Var.c = i;
                            oz4Var.f = oz4Var.e.getAndSet(0);
                            oz4Var.a = 0;
                            oz4Var.b = j;
                        } else {
                            oz4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(oz4Var.d);
                    break;
                }
                break;
            case 2:
                rw6 rw6Var = (rw6) obj;
                rw6Var.j = false;
                rw6Var.e();
                break;
            case 3:
                ((Runnable) obj).run();
                break;
            case 4:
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
