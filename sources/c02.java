// default package

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c02 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yz1 yz1Var = ((l) obj).n1.R3;
                Objects.requireNonNull(yz1Var);
                nm.h3(new ep1(yz1Var, (byte) 19));
                break;
            case 1:
                nw4 nw4Var = (nw4) obj;
                if (nw4Var.J.get()) {
                    long j2 = nw4Var.b;
                    if (j2 == 0) {
                        nw4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = nw4Var.a;
                        if (j3 >= 1000000000) {
                            nw4Var.c = i;
                            nw4Var.f = nw4Var.e.getAndSet(0);
                            nw4Var.a = 0;
                            nw4Var.b = j;
                        } else {
                            nw4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(nw4Var.d);
                    break;
                }
                break;
            case 2:
                er6 er6Var = (er6) obj;
                er6Var.j = false;
                er6Var.e();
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
