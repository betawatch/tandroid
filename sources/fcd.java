// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class fcd implements gs4 {
    public final /* synthetic */ Context a;

    public fcd(Context context) {
        this.a = context;
    }

    @Override // gs4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // gs4
    public final void b() {
        Utilities.e.b(new jh1(this.a, (byte) 29));
    }
}
