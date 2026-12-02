// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p8d b;

    public /* synthetic */ o8d(p8d p8dVar, byte b) {
        this.a = b;
        this.b = p8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f8d a;
        byte b = this.a;
        p8d p8dVar = this.b;
        switch (b) {
            case 0:
                if (p8dVar.w != 0) {
                    p8dVar.i(false);
                    break;
                }
                break;
            default:
                int i = p8dVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    p8dVar.H = i2;
                    if (i2 == 0) {
                        if (p8dVar.I) {
                            a = p8dVar.r;
                        } else {
                            View view = p8dVar.F;
                            RectF rectF = d7d.e;
                            WeakHashMap weakHashMap = pmc.a;
                            a = d7d.a(imc.a(view), view, view.getRootView());
                        }
                        p8dVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
