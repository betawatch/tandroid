// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class udd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vdd b;

    public /* synthetic */ udd(vdd vddVar, byte b) {
        this.a = b;
        this.b = vddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ndd a;
        byte b = this.a;
        vdd vddVar = this.b;
        switch (b) {
            case 0:
                if (vddVar.w != 0) {
                    vddVar.i(false);
                    break;
                }
                break;
            default:
                int i = vddVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    vddVar.H = i2;
                    if (i2 == 0) {
                        if (vddVar.I) {
                            a = vddVar.r;
                        } else {
                            View view = vddVar.F;
                            RectF rectF = lcd.e;
                            WeakHashMap weakHashMap = rrc.a;
                            a = lcd.a(krc.a(view), view, view.getRootView());
                        }
                        vddVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
