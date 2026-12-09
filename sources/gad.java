// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class gad implements sr4 {
    public final /* synthetic */ Context a;

    public gad(Context context) {
        this.a = context;
    }

    @Override // sr4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // sr4
    public final void b() {
        Utilities.e.b(new ih1(this.a, (byte) 29));
    }
}
