// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ldd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mdd b;

    public /* synthetic */ ldd(mdd mddVar, byte b) {
        this.a = b;
        this.b = mddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        edd a;
        byte b = this.a;
        mdd mddVar = this.b;
        switch (b) {
            case 0:
                if (mddVar.w != 0) {
                    mddVar.i(false);
                    break;
                }
                break;
            default:
                int i = mddVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    mddVar.H = i2;
                    if (i2 == 0) {
                        if (mddVar.I) {
                            a = mddVar.r;
                        } else {
                            View view = mddVar.F;
                            RectF rectF = ccd.e;
                            WeakHashMap weakHashMap = jrc.a;
                            a = ccd.a(crc.a(view), view, view.getRootView());
                        }
                        mddVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
