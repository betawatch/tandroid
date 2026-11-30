// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class o5d implements lp4 {
    public final /* synthetic */ Context a;

    public o5d(Context context) {
        this.a = context;
    }

    @Override // lp4
    public final void a() {
        x xVar = x.v;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.u);
        xVar.b.postDelayed(xVar.u, 30000L);
    }

    @Override // lp4
    public final void b() {
        Utilities.e.c(new zf1(this.a, (byte) 29));
    }
}
