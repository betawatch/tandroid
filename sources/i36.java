// default package

import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ i36(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e7a e7aVar;
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                r36 r36Var = sVar.x;
                if (sVar.o0 && sVar.getVisibility() == 0 && !sVar.O(true)) {
                    r36Var.setAlpha(1.0f);
                    r36Var.setScaleX(1.0f);
                    r36Var.setScaleY(1.0f);
                    sVar.K.setAlpha(1.0f);
                    break;
                }
                break;
            case 1:
                e7a e7aVar2 = sVar.a0;
                if (e7aVar2 != null && e7aVar2.a == 3) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long j = sVar.K0;
                    if (j == 0 || elapsedRealtimeNanos - j >= 70000000) {
                        sVar.a0();
                        break;
                    }
                }
                break;
            case 2:
                OvershootInterpolator overshootInterpolator = s.M2;
                sVar.Y();
                break;
            case 3:
                OvershootInterpolator overshootInterpolator2 = s.M2;
                sVar.r();
                break;
            default:
                OvershootInterpolator overshootInterpolator3 = s.M2;
                f7a f7aVar = sVar.V;
                if (f7aVar != null && (e7aVar = sVar.a0) != null) {
                    if (e7aVar.a != 3) {
                        if (e7aVar.e) {
                            f7aVar.v();
                            break;
                        }
                    } else {
                        sVar.C();
                        break;
                    }
                }
                break;
        }
    }
}
