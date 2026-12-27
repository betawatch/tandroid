// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h00 extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public h00(m00 m00Var, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(m00Var);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        m00 m00Var = (m00) this.a.get();
        if (m00Var == null || m00Var.Q) {
            return;
        }
        if (this.b != m00Var.f0 || m00Var.e0 < 0) {
            return;
        }
        if (i == 0) {
            m00Var.t();
            return;
        }
        if ((i == 3 || i == 1) && !m00Var.g0) {
            c00 c00Var = m00Var.h0;
            an.r(c00Var);
            an.i3(c00Var, 2500L);
        }
    }
}
