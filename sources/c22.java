// default package

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class c22 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y12 y12Var = ((l) obj).n1.R3;
                Objects.requireNonNull(y12Var);
                cn.g3(new xq1(y12Var, (byte) 19));
                break;
            case 1:
                r05 r05Var = (r05) obj;
                if (r05Var.J.get()) {
                    long j2 = r05Var.b;
                    if (j2 == 0) {
                        r05Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = r05Var.a;
                        if (j3 >= 1000000000) {
                            r05Var.c = i;
                            r05Var.f = r05Var.e.getAndSet(0);
                            r05Var.a = 0;
                            r05Var.b = j;
                        } else {
                            r05Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(r05Var.d);
                    break;
                }
                break;
            case 2:
                ux6 ux6Var = (ux6) obj;
                ux6Var.j = false;
                ux6Var.e();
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
