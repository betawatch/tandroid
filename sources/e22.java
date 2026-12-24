// default package

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e22 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a22 a22Var = ((l) obj).n1.R3;
                Objects.requireNonNull(a22Var);
                cn.g3(new zq1(a22Var, (byte) 19));
                break;
            case 1:
                t05 t05Var = (t05) obj;
                if (t05Var.J.get()) {
                    long j2 = t05Var.b;
                    if (j2 == 0) {
                        t05Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = t05Var.a;
                        if (j3 >= 1000000000) {
                            t05Var.c = i;
                            t05Var.f = t05Var.e.getAndSet(0);
                            t05Var.a = 0;
                            t05Var.b = j;
                        } else {
                            t05Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(t05Var.d);
                    break;
                }
                break;
            case 2:
                cy6 cy6Var = (cy6) obj;
                cy6Var.j = false;
                cy6Var.e();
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
