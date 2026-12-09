// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class acd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bcd b;

    public /* synthetic */ acd(bcd bcdVar, byte b) {
        this.a = b;
        this.b = bcdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sbd a;
        byte b = this.a;
        bcd bcdVar = this.b;
        switch (b) {
            case 0:
                if (bcdVar.w != 0) {
                    bcdVar.i(false);
                    break;
                }
                break;
            default:
                int i = bcdVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    bcdVar.H = i2;
                    if (i2 == 0) {
                        if (bcdVar.I) {
                            a = bcdVar.r;
                        } else {
                            View view = bcdVar.F;
                            RectF rectF = qad.e;
                            WeakHashMap weakHashMap = aqc.a;
                            a = qad.a(tpc.a(view), view, view.getRootView());
                        }
                        bcdVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
