// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class n2g implements ct4 {
    public final /* synthetic */ Context a;

    public n2g(Context context) {
        this.a = context;
    }

    @Override // ct4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // ct4
    public final void b() {
        Utilities.e.b(new rh1(this.a, (byte) 29));
    }
}
