// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k7d b;

    public /* synthetic */ j7d(k7d k7dVar, byte b) {
        this.a = b;
        this.b = k7dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k7d k7dVar = this.b;
        switch (b) {
            case 0:
                if (k7dVar.w != 0) {
                    k7dVar.i(false);
                    break;
                }
                break;
            default:
                int i = k7dVar.H - 1;
                k7dVar.H = i;
                if (i == 0) {
                    View view = k7dVar.F;
                    RectF rectF = y5d.e;
                    WeakHashMap weakHashMap = hlc.a;
                    k7dVar.k(y5d.a(alc.a(view), view, view.getRootView()), false);
                    break;
                }
                break;
        }
    }
}
