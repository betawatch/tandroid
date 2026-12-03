// default package

import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cu4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fu4 fu4Var = (fu4) obj;
                if (fu4Var.G.get()) {
                    long j2 = fu4Var.b;
                    if (j2 == 0) {
                        fu4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = fu4Var.a;
                        if (j3 >= 1000000000) {
                            fu4Var.c = i;
                            fu4Var.f = fu4Var.e.getAndSet(0);
                            fu4Var.a = 0;
                            fu4Var.b = j;
                        } else {
                            fu4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(fu4Var.d);
                    break;
                }
                break;
            case 1:
                ko6 ko6Var = (ko6) obj;
                ko6Var.j = false;
                ko6Var.e();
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
