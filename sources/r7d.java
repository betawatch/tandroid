// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class r7d implements ar4 {
    public final /* synthetic */ Context a;

    public r7d(Context context) {
        this.a = context;
    }

    @Override // ar4
    public final void a() {
        x xVar = x.v;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.u);
        xVar.b.postDelayed(xVar.u, 30000L);
    }

    @Override // ar4
    public final void b() {
        Utilities.e.c(new yg1(this.a, (byte) 29));
    }
}
