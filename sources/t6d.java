// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class t6d implements hq4 {
    public final /* synthetic */ Context a;

    public t6d(Context context) {
        this.a = context;
    }

    @Override // hq4
    public final void a() {
        x xVar = x.v;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.u);
        xVar.b.postDelayed(xVar.u, 30000L);
    }

    @Override // hq4
    public final void b() {
        Utilities.e.c(new lg1(this.a, (byte) 29));
    }
}
