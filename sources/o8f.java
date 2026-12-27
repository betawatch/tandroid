// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o8f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p8f b;

    public /* synthetic */ o8f(p8f p8fVar, byte b) {
        this.a = b;
        this.b = p8fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h8f a;
        byte b = this.a;
        p8f p8fVar = this.b;
        switch (b) {
            case 0:
                if (p8fVar.w != 0) {
                    p8fVar.i(false);
                    break;
                }
                break;
            default:
                int i = p8fVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    p8fVar.K = i2;
                    if (i2 == 0) {
                        if (p8fVar.L) {
                            a = p8fVar.r;
                        } else {
                            View view = p8fVar.I;
                            RectF rectF = f7f.e;
                            WeakHashMap weakHashMap = dme.a;
                            a = f7f.a(wle.a(view), view, view.getRootView());
                        }
                        p8fVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
