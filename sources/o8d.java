// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
