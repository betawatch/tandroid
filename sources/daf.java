// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class daf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eaf b;

    public /* synthetic */ daf(eaf eafVar, byte b) {
        this.a = b;
        this.b = eafVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w9f a;
        byte b = this.a;
        eaf eafVar = this.b;
        switch (b) {
            case 0:
                if (eafVar.w != 0) {
                    eafVar.i(false);
                    break;
                }
                break;
            default:
                int i = eafVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    eafVar.K = i2;
                    if (i2 == 0) {
                        if (eafVar.L) {
                            a = eafVar.r;
                        } else {
                            View view = eafVar.I;
                            RectF rectF = u8f.e;
                            WeakHashMap weakHashMap = sne.a;
                            a = u8f.a(lne.a(view), view, view.getRootView());
                        }
                        eafVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
