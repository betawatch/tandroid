// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class eag implements oq4 {
    public final /* synthetic */ Context a;

    public eag(Context context) {
        this.a = context;
    }

    @Override // oq4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // oq4
    public final void b() {
        Utilities.e.b(new ch1(this.a, (byte) 29));
    }
}
