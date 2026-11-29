// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class h4d implements lp4 {
    public final /* synthetic */ Context a;

    public h4d(Context context) {
        this.a = context;
    }

    @Override // lp4
    public final void a() {
        x xVar = x.v;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.u);
        xVar.b.postDelayed(xVar.u, 30000L);
    }

    @Override // lp4
    public final void b() {
        Utilities.e.c(new xg1(this.a, (byte) 29));
    }
}
