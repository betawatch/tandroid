// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
