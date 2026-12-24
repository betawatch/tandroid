// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public cz(hz hzVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(hzVar);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        hz hzVar = (hz) this.a.get();
        if (hzVar == null || hzVar.N) {
            return;
        }
        if (this.b != hzVar.c0 || hzVar.b0 < 0) {
            return;
        }
        if (i == 0) {
            hzVar.t();
            return;
        }
        if ((i == 3 || i == 1) && !hzVar.d0) {
            yy yyVar = hzVar.e0;
            bm.r(yyVar);
            bm.h3(yyVar, 2500L);
        }
    }
}
