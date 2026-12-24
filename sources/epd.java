// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class epd implements gx4 {
    public final /* synthetic */ Context a;

    public epd(Context context) {
        this.a = context;
    }

    @Override // gx4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // gx4
    public final void b() {
        Utilities.e.b(new bj1(this.a, (byte) 29));
    }
}
