// default package

import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kv4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kv4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nv4 nv4Var = (nv4) obj;
                if (nv4Var.G.get()) {
                    long j2 = nv4Var.b;
                    if (j2 == 0) {
                        nv4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = nv4Var.a;
                        if (j3 >= 1000000000) {
                            nv4Var.c = i;
                            nv4Var.f = nv4Var.e.getAndSet(0);
                            nv4Var.a = 0;
                            nv4Var.b = j;
                        } else {
                            nv4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(nv4Var.d);
                    break;
                }
                break;
            case 1:
                fr6 fr6Var = (fr6) obj;
                fr6Var.j = false;
                fr6Var.e();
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
