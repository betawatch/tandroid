// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class r7d implements cr4 {
    public final /* synthetic */ Context a;

    public r7d(Context context) {
        this.a = context;
    }

    @Override // cr4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // cr4
    public final void b() {
        Utilities.e.b(new zg1(this.a, (byte) 29));
    }
}
