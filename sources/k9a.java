// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k9a extends t9a {
    public final /* synthetic */ l9a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(l9a l9aVar, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.L = l9aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = pl.M(78.0f) + getMeasuredHeight();
        l9a l9aVar = this.L;
        l9aVar.g2 = M;
        l9aVar.f2.G();
    }
}
