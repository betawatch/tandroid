// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qaa extends zaa {
    public final /* synthetic */ raa L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qaa(raa raaVar, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.L = raaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = bm.M(78.0f) + getMeasuredHeight();
        raa raaVar = this.L;
        raaVar.g2 = M;
        raaVar.f2.G();
    }
}
