// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class h9d implements kr4 {
    public final /* synthetic */ Context a;

    public h9d(Context context) {
        this.a = context;
    }

    @Override // kr4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // kr4
    public final void b() {
        Utilities.e.b(new yg1(this.a, (byte) 29));
    }
}
