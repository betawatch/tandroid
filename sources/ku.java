// default package

import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.a;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ ku(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 10;
        l lVar = this.b;
        switch (b) {
            case 0:
                float currentProgress = 0.7f - lVar.l0.h0.getCurrentProgress();
                if (currentProgress > 0.0f) {
                    float f = currentProgress < 0.25f ? 0.01f : 0.02f;
                    b86 b86Var = lVar.l0.h0;
                    b86Var.a(true, b86Var.getCurrentProgress() + f);
                    pm.i3(lVar.n0, 100L);
                    break;
                }
                break;
            case 1:
                pm.h3(new ku(lVar, b2));
                break;
            case 2:
                lVar.O.a(true);
                break;
            case 3:
                lVar.O.a(true);
                break;
            case 4:
                pm.h3(new ku(lVar, b2));
                break;
            case 5:
                lVar.a0();
                break;
            case 6:
                a aVar = lVar.k0;
                if (aVar != null) {
                    aVar.setLayerType(0, null);
                    lVar.d0 = (byte) 0;
                    lVar.K();
                    break;
                }
                break;
            case 7:
                lVar.f0();
                break;
            case 8:
                e T = LaunchActivity.T();
                if (T != null) {
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    T.showAsSheet(new n6g(new hu(lVar, (byte) 3)), uh0Var);
                    break;
                }
                break;
            case 9:
                a aVar2 = lVar.k0;
                if (aVar2 != null && lVar.j0 != null) {
                    aVar2.setLayerType(0, null);
                    lVar.d0 = (byte) 0;
                    pm.x1(lVar.P.getCurrentFocus());
                    break;
                }
                break;
            case 10:
                lVar.d0();
                break;
            default:
                try {
                    if (lVar.j0.getParent() != null) {
                        ((WindowManager) lVar.P.getSystemService("window")).removeView(lVar.j0);
                        break;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
                break;
        }
    }
}
