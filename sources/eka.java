// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eka extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ tla u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eka(tla tlaVar, Context context, wue wueVar) {
        super(context, wueVar);
        this.u0 = tlaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.u0.j1(i);
    }
}
