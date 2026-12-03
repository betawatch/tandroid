// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o9d b;

    public /* synthetic */ n9d(o9d o9dVar, byte b) {
        this.a = b;
        this.b = o9dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e9d a;
        byte b = this.a;
        o9d o9dVar = this.b;
        switch (b) {
            case 0:
                if (o9dVar.w != 0) {
                    o9dVar.i(false);
                    break;
                }
                break;
            default:
                int i = o9dVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    o9dVar.H = i2;
                    if (i2 == 0) {
                        if (o9dVar.I) {
                            a = o9dVar.r;
                        } else {
                            View view = o9dVar.F;
                            RectF rectF = c8d.e;
                            WeakHashMap weakHashMap = knc.a;
                            a = c8d.a(dnc.a(view), view, view.getRootView());
                        }
                        o9dVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
