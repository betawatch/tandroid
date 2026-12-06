// default package

import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ou4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ou4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ru4 ru4Var = (ru4) obj;
                if (ru4Var.G.get()) {
                    long j2 = ru4Var.b;
                    if (j2 == 0) {
                        ru4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = ru4Var.a;
                        if (j3 >= 1000000000) {
                            ru4Var.c = i;
                            ru4Var.f = ru4Var.e.getAndSet(0);
                            ru4Var.a = 0;
                            ru4Var.b = j;
                        } else {
                            ru4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(ru4Var.d);
                    break;
                }
                break;
            case 1:
                ap6 ap6Var = (ap6) obj;
                ap6Var.j = false;
                ap6Var.e();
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
