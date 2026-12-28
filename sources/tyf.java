// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class tyf implements bt4 {
    public final /* synthetic */ Context a;

    public tyf(Context context) {
        this.a = context;
    }

    @Override // bt4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // bt4
    public final void b() {
        Utilities.e.b(new qh1(this.a, (byte) 29));
    }
}
