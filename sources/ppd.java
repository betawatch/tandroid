// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ppd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qpd b;

    public /* synthetic */ ppd(qpd qpdVar, byte b) {
        this.a = b;
        this.b = qpdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ipd a;
        byte b = this.a;
        qpd qpdVar = this.b;
        switch (b) {
            case 0:
                if (qpdVar.w != 0) {
                    qpdVar.i(false);
                    break;
                }
                break;
            default:
                int i = qpdVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    qpdVar.K = i2;
                    if (i2 == 0) {
                        if (qpdVar.L) {
                            a = qpdVar.r;
                        } else {
                            View view = qpdVar.I;
                            RectF rectF = fod.e;
                            WeakHashMap weakHashMap = b3d.a;
                            a = fod.a(u2d.a(view), view, view.getRootView());
                        }
                        qpdVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
