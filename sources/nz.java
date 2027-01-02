// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public nz(sz szVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(szVar);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        sz szVar = (sz) this.a.get();
        if (szVar == null || szVar.Q) {
            return;
        }
        if (this.b != szVar.f0 || szVar.e0 < 0) {
            return;
        }
        if (i == 0) {
            szVar.t();
            return;
        }
        if ((i == 3 || i == 1) && !szVar.g0) {
            iz izVar = szVar.h0;
            pm.r(izVar);
            pm.i3(izVar, 2500L);
        }
    }
}
