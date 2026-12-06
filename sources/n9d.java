// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class n9d implements mr4 {
    public final /* synthetic */ Context a;

    public n9d(Context context) {
        this.a = context;
    }

    @Override // mr4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // mr4
    public final void b() {
        Utilities.e.b(new eh1(this.a, (byte) 29));
    }
}
