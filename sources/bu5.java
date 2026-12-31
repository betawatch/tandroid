// default package

import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ bu5(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                lu5 lu5Var = sVar.y;
                if (sVar.p0 && sVar.getVisibility() == 0 && !sVar.R(true)) {
                    lu5Var.setAlpha(1.0f);
                    lu5Var.setScaleX(1.0f);
                    lu5Var.setScaleY(1.0f);
                    sVar.L.setAlpha(1.0f);
                    break;
                }
                break;
            case 1:
                jt9 jt9Var = sVar.b0;
                if (jt9Var != null && jt9Var.a == 3) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long j = sVar.L0;
                    if (j == 0 || elapsedRealtimeNanos - j >= 70000000) {
                        sVar.d0();
                        break;
                    }
                }
                break;
            case 2:
                OvershootInterpolator overshootInterpolator = s.T2;
                sVar.b0();
                break;
            case 3:
                OvershootInterpolator overshootInterpolator2 = s.T2;
                sVar.r();
                break;
            default:
                OvershootInterpolator overshootInterpolator3 = s.T2;
                sVar.E();
                break;
        }
    }
}
