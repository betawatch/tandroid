// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class bcd implements fs4 {
    public final /* synthetic */ Context a;

    public bcd(Context context) {
        this.a = context;
    }

    @Override // fs4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // fs4
    public final void b() {
        Utilities.e.b(new jh1(this.a, (byte) 29));
    }
}
