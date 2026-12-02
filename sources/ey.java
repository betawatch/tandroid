// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ey extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public ey(jy jyVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(jyVar);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        jy jyVar = (jy) this.a.get();
        if (jyVar == null || jyVar.N) {
            return;
        }
        if (this.b != jyVar.c0 || jyVar.b0 < 0) {
            return;
        }
        if (i == 0) {
            jyVar.t();
            return;
        }
        if ((i == 3 || i == 1) && !jyVar.d0) {
            zx zxVar = jyVar.e0;
            gl.r(zxVar);
            gl.e3(zxVar, 2500L);
        }
    }
}
