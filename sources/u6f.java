// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class u6f implements zw4 {
    public final /* synthetic */ Context a;

    public u6f(Context context) {
        this.a = context;
    }

    @Override // zw4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // zw4
    public final void b() {
        Utilities.e.b(new bj1(this.a, (byte) 29));
    }
}
