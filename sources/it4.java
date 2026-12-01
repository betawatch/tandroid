// default package

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class it4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ it4(Object obj, byte b) {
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
                lt4 lt4Var = (lt4) obj;
                if (lt4Var.G.get()) {
                    long j2 = lt4Var.b;
                    if (j2 == 0) {
                        lt4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = lt4Var.a;
                        if (j3 >= 1000000000) {
                            lt4Var.c = i;
                            lt4Var.f = lt4Var.e.getAndSet(0);
                            lt4Var.a = 0;
                            lt4Var.b = j;
                        } else {
                            lt4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(lt4Var.d);
                    break;
                }
                break;
            case 1:
                qn6 qn6Var = (qn6) obj;
                qn6Var.j = false;
                qn6Var.e();
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            case 3:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                break;
            case 4:
                nua nuaVar = (nua) obj;
                Rect rect = nuaVar.m;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - nuaVar.h > 32 && !nuaVar.j && !rect.isEmpty()) {
                    nuaVar.h = currentTimeMillis;
                    nuaVar.j = true;
                    nuaVar.o.set(rect);
                    nuaVar.a.postRunnable(new mua(nuaVar, (nuaVar.d + 1) % 2, b2));
                }
                rect.set(0, 0, 0, 0);
                nuaVar.l = false;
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
