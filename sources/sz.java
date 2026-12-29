// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public sz(xz xzVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(xzVar);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        xz xzVar = (xz) this.a.get();
        if (xzVar == null || xzVar.Q) {
            return;
        }
        if (this.b != xzVar.f0 || xzVar.e0 < 0) {
            return;
        }
        if (i == 0) {
            xzVar.t();
            return;
        }
        if ((i == 3 || i == 1) && !xzVar.g0) {
            nz nzVar = xzVar.h0;
            nm.r(nzVar);
            nm.i3(nzVar, 2500L);
        }
    }
}
