// default package

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ht4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ht4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                kt4 kt4Var = (kt4) obj;
                if (kt4Var.G.get()) {
                    long j2 = kt4Var.b;
                    if (j2 == 0) {
                        kt4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = kt4Var.a;
                        if (j3 >= 1000000000) {
                            kt4Var.c = i;
                            kt4Var.f = kt4Var.e.getAndSet(0);
                            kt4Var.a = 0;
                            kt4Var.b = j;
                        } else {
                            kt4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(kt4Var.d);
                    break;
                }
                break;
            case 1:
                pn6 pn6Var = (pn6) obj;
                pn6Var.j = false;
                pn6Var.e();
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            case 3:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                break;
            case 4:
                oua ouaVar = (oua) obj;
                Rect rect = ouaVar.m;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - ouaVar.h > 32 && !ouaVar.j && !rect.isEmpty()) {
                    ouaVar.h = currentTimeMillis;
                    ouaVar.j = true;
                    ouaVar.o.set(rect);
                    ouaVar.a.postRunnable(new nua(ouaVar, (ouaVar.d + 1) % 2, b2));
                }
                rect.set(0, 0, 0, 0);
                ouaVar.l = false;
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
