// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class pmd implements cw4 {
    public final /* synthetic */ Context a;

    public pmd(Context context) {
        this.a = context;
    }

    @Override // cw4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // cw4
    public final void b() {
        Utilities.e.b(new di1(this.a, (byte) 29));
    }
}
