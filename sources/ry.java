// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
