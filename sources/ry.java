// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ry extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public ry(wy wyVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(wyVar);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        wy wyVar = (wy) this.a.get();
        if (wyVar == null || wyVar.N) {
            return;
        }
        if (this.b != wyVar.c0 || wyVar.b0 < 0) {
            return;
        }
        if (i == 0) {
            wyVar.t();
            return;
        }
        if ((i == 3 || i == 1) && !wyVar.d0) {
            ny nyVar = wyVar.e0;
            ol.r(nyVar);
            ol.e3(nyVar, 2500L);
        }
    }
}
