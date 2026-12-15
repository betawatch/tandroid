// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class dcd implements gs4 {
    public final /* synthetic */ Context a;

    public dcd(Context context) {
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
