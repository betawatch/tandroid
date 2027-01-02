// default package

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class my1 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ my1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                iy1 iy1Var = ((l) obj).n1.R3;
                Objects.requireNonNull(iy1Var);
                pm.h3(new ko1(iy1Var, (byte) 19));
                break;
            case 1:
                es4 es4Var = (es4) obj;
                if (es4Var.J.get()) {
                    long j2 = es4Var.b;
                    if (j2 == 0) {
                        es4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = es4Var.a;
                        if (j3 >= 1000000000) {
                            es4Var.c = i;
                            es4Var.f = es4Var.e.getAndSet(0);
                            es4Var.a = 0;
                            es4Var.b = j;
                        } else {
                            es4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(es4Var.d);
                    break;
                }
                break;
            case 2:
                gm6 gm6Var = (gm6) obj;
                gm6Var.j = false;
                gm6Var.e();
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
