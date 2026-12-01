// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
