// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hya extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ m0b u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hya(m0b m0bVar, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.u0 = m0bVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.u0.h1(i);
    }
}
