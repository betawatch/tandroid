// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class s6d implements iq4 {
    public final /* synthetic */ Context a;

    public s6d(Context context) {
        this.a = context;
    }

    @Override // iq4
    public final void a() {
        x xVar = x.v;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.u);
        xVar.b.postDelayed(xVar.u, 30000L);
    }

    @Override // iq4
    public final void b() {
        Utilities.e.c(new lg1(this.a, (byte) 29));
    }
}
