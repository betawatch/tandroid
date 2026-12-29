// default package

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class d02 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zz1 zz1Var = ((l) obj).n1.R3;
                Objects.requireNonNull(zz1Var);
                nm.h3(new jp1(zz1Var, (byte) 19));
                break;
            case 1:
                ow4 ow4Var = (ow4) obj;
                if (ow4Var.J.get()) {
                    long j2 = ow4Var.b;
                    if (j2 == 0) {
                        ow4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = ow4Var.a;
                        if (j3 >= 1000000000) {
                            ow4Var.c = i;
                            ow4Var.f = ow4Var.e.getAndSet(0);
                            ow4Var.a = 0;
                            ow4Var.b = j;
                        } else {
                            ow4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(ow4Var.d);
                    break;
                }
                break;
            case 2:
                es6 es6Var = (es6) obj;
                es6Var.j = false;
                es6Var.e();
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
