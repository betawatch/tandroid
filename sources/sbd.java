// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class sbd implements ds4 {
    public final /* synthetic */ Context a;

    public sbd(Context context) {
        this.a = context;
    }

    @Override // ds4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // ds4
    public final void b() {
        Utilities.e.b(new jh1(this.a, (byte) 29));
    }
}
