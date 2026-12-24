// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ofd implements gs4 {
    public final /* synthetic */ Context a;

    public ofd(Context context) {
        this.a = context;
    }

    @Override // gs4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // gs4
    public final void b() {
        Utilities.e.b(new gh1(this.a, (byte) 29));
    }
}
