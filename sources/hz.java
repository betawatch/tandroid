// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public hz(mz mzVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(mzVar);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        mz mzVar = (mz) this.a.get();
        if (mzVar == null || mzVar.Q) {
            return;
        }
        if (this.b != mzVar.f0 || mzVar.e0 < 0) {
            return;
        }
        if (i == 0) {
            mzVar.t();
            return;
        }
        if ((i == 3 || i == 1) && !mzVar.g0) {
            dz dzVar = mzVar.h0;
            cm.r(dzVar);
            cm.g3(dzVar, 2500L);
        }
    }
}
