// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class und implements ex4 {
    public final /* synthetic */ Context a;

    public und(Context context) {
        this.a = context;
    }

    @Override // ex4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // ex4
    public final void b() {
        Utilities.e.b(new zi1(this.a, (byte) 29));
    }
}
