// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class j8f implements ax4 {
    public final /* synthetic */ Context a;

    public j8f(Context context) {
        this.a = context;
    }

    @Override // ax4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // ax4
    public final void b() {
        Utilities.e.b(new cj1(this.a, (byte) 29));
    }
}
