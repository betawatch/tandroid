// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tba extends cca {
    public final /* synthetic */ uba L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tba(uba ubaVar, Context context, cyb cybVar) {
        super(context, cybVar);
        this.L = ubaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = bm.M(78.0f) + getMeasuredHeight();
        uba ubaVar = this.L;
        ubaVar.g2 = M;
        ubaVar.f2.G();
    }
}
