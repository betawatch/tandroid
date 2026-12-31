// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public oz(tz tzVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(tzVar);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        tz tzVar = (tz) this.a.get();
        if (tzVar == null || tzVar.Q) {
            return;
        }
        if (this.b != tzVar.f0 || tzVar.e0 < 0) {
            return;
        }
        if (i == 0) {
            tzVar.t();
            return;
        }
        if ((i == 3 || i == 1) && !tzVar.g0) {
            jz jzVar = tzVar.h0;
            pm.r(jzVar);
            pm.i3(jzVar, 2500L);
        }
    }
}
