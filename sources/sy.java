// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class sy extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public sy(xy xyVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(xyVar);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        xy xyVar = (xy) this.a.get();
        if (xyVar == null || xyVar.N) {
            return;
        }
        if (this.b != xyVar.c0 || xyVar.b0 < 0) {
            return;
        }
        if (i == 0) {
            xyVar.t();
            return;
        }
        if ((i == 3 || i == 1) && !xyVar.d0) {
            oy oyVar = xyVar.e0;
            pl.r(oyVar);
            pl.f3(oyVar, 2500L);
        }
    }
}
