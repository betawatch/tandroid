// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class gfb extends lh6 {
    public final /* synthetic */ ffb V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfb(ffb ffbVar, Context context, float f) {
        super(context, f);
        this.V = ffbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = (View) this.V.e;
        if (view != null) {
            view.invalidate();
        }
    }
}
