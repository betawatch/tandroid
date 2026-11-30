// default package

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ls4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ls4(Object obj, byte b) {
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
                os4 os4Var = (os4) obj;
                if (os4Var.G.get()) {
                    long j2 = os4Var.b;
                    if (j2 == 0) {
                        os4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = os4Var.a;
                        if (j3 >= 1000000000) {
                            os4Var.c = i;
                            os4Var.f = os4Var.e.getAndSet(0);
                            os4Var.a = 0;
                            os4Var.b = j;
                        } else {
                            os4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(os4Var.d);
                    break;
                }
                break;
            case 1:
                sm6 sm6Var = (sm6) obj;
                sm6Var.j = false;
                sm6Var.c();
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            case 3:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                break;
            case 4:
                jta jtaVar = (jta) obj;
                Rect rect = jtaVar.m;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - jtaVar.h > 32 && !jtaVar.j && !rect.isEmpty()) {
                    jtaVar.h = currentTimeMillis;
                    jtaVar.j = true;
                    jtaVar.o.set(rect);
                    jtaVar.a.postRunnable(new ita(jtaVar, (jtaVar.d + 1) % 2, b2));
                }
                rect.set(0, 0, 0, 0);
                jtaVar.l = false;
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
