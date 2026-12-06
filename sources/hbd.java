// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hbd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ibd b;

    public /* synthetic */ hbd(ibd ibdVar, byte b) {
        this.a = b;
        this.b = ibdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zad a;
        byte b = this.a;
        ibd ibdVar = this.b;
        switch (b) {
            case 0:
                if (ibdVar.w != 0) {
                    ibdVar.i(false);
                    break;
                }
                break;
            default:
                int i = ibdVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    ibdVar.H = i2;
                    if (i2 == 0) {
                        if (ibdVar.I) {
                            a = ibdVar.r;
                        } else {
                            View view = ibdVar.F;
                            RectF rectF = x9d.e;
                            WeakHashMap weakHashMap = gpc.a;
                            a = x9d.a(zoc.a(view), view, view.getRootView());
                        }
                        ibdVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
