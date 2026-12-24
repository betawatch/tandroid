// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ihd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jhd b;

    public /* synthetic */ ihd(jhd jhdVar, byte b) {
        this.a = b;
        this.b = jhdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bhd a;
        byte b = this.a;
        jhd jhdVar = this.b;
        switch (b) {
            case 0:
                if (jhdVar.w != 0) {
                    jhdVar.i(false);
                    break;
                }
                break;
            default:
                int i = jhdVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    jhdVar.H = i2;
                    if (i2 == 0) {
                        if (jhdVar.I) {
                            a = jhdVar.r;
                        } else {
                            View view = jhdVar.F;
                            RectF rectF = yfd.e;
                            WeakHashMap weakHashMap = cvc.a;
                            a = yfd.a(vuc.a(view), view, view.getRootView());
                        }
                        jhdVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
