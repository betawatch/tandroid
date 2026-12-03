// default package

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class bu4 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bu4(Object obj, byte b) {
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
                eu4 eu4Var = (eu4) obj;
                if (eu4Var.G.get()) {
                    long j2 = eu4Var.b;
                    if (j2 == 0) {
                        eu4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = eu4Var.a;
                        if (j3 >= 1000000000) {
                            eu4Var.c = i;
                            eu4Var.f = eu4Var.e.getAndSet(0);
                            eu4Var.a = 0;
                            eu4Var.b = j;
                        } else {
                            eu4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(eu4Var.d);
                    break;
                }
                break;
            case 1:
                jo6 jo6Var = (jo6) obj;
                jo6Var.j = false;
                jo6Var.e();
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            case 3:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                break;
            case 4:
                hva hvaVar = (hva) obj;
                Rect rect = hvaVar.m;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - hvaVar.h > 32 && !hvaVar.j && !rect.isEmpty()) {
                    hvaVar.h = currentTimeMillis;
                    hvaVar.j = true;
                    hvaVar.o.set(rect);
                    hvaVar.a.postRunnable(new gva(hvaVar, (hvaVar.d + 1) % 2, b2));
                }
                rect.set(0, 0, 0, 0);
                hvaVar.l = false;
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
