// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d6d b;

    public /* synthetic */ c6d(d6d d6dVar, byte b) {
        this.a = b;
        this.b = d6dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d6d d6dVar = this.b;
        switch (b) {
            case 0:
                if (d6dVar.w != 0) {
                    d6dVar.i(false);
                    break;
                }
                break;
            default:
                int i = d6dVar.H - 1;
                d6dVar.H = i;
                if (i == 0) {
                    View view = d6dVar.F;
                    RectF rectF = r4d.e;
                    WeakHashMap weakHashMap = lkc.a;
                    d6dVar.k(r4d.a(ekc.a(view), view, view.getRootView()), false);
                    break;
                }
                break;
        }
    }
}
