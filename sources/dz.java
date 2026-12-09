// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public dz(iz izVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(izVar);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        iz izVar = (iz) this.a.get();
        if (izVar == null || izVar.N) {
            return;
        }
        if (this.b != izVar.c0 || izVar.b0 < 0) {
            return;
        }
        if (i == 0) {
            izVar.u();
            return;
        }
        if ((i == 3 || i == 1) && !izVar.d0) {
            yy yyVar = izVar.e0;
            bm.r(yyVar);
            bm.g3(yyVar, 2500L);
        }
    }
}
