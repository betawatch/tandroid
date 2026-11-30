// default package

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gs4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gs4(Object obj, byte b) {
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
                js4 js4Var = (js4) obj;
                if (js4Var.G.get()) {
                    long j2 = js4Var.b;
                    if (j2 == 0) {
                        js4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = js4Var.a;
                        if (j3 >= 1000000000) {
                            js4Var.c = i;
                            js4Var.f = js4Var.e.getAndSet(0);
                            js4Var.a = 0;
                            js4Var.b = j;
                        } else {
                            js4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(js4Var.d);
                    break;
                }
                break;
            case 1:
                ol6 ol6Var = (ol6) obj;
                ol6Var.j = false;
                ol6Var.c();
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            case 3:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                break;
            case 4:
                bsa bsaVar = (bsa) obj;
                Rect rect = bsaVar.m;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - bsaVar.h > 32 && !bsaVar.j && !rect.isEmpty()) {
                    bsaVar.h = currentTimeMillis;
                    bsaVar.j = true;
                    bsaVar.o.set(rect);
                    bsaVar.a.postRunnable(new asa(bsaVar, (bsaVar.d + 1) % 2, b2));
                }
                rect.set(0, 0, 0, 0);
                bsaVar.l = false;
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
