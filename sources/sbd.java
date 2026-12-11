// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sbd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tbd b;

    public /* synthetic */ sbd(tbd tbdVar, byte b) {
        this.a = b;
        this.b = tbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kbd a;
        byte b = this.a;
        tbd tbdVar = this.b;
        switch (b) {
            case 0:
                if (tbdVar.w != 0) {
                    tbdVar.i(false);
                    break;
                }
                break;
            default:
                int i = tbdVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    tbdVar.H = i2;
                    if (i2 == 0) {
                        if (tbdVar.I) {
                            a = tbdVar.r;
                        } else {
                            View view = tbdVar.F;
                            RectF rectF = iad.e;
                            WeakHashMap weakHashMap = qpc.a;
                            a = iad.a(jpc.a(view), view, view.getRootView());
                        }
                        tbdVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
