// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nba extends wba {
    public final /* synthetic */ oba L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nba(oba obaVar, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.L = obaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = bm.M(78.0f) + getMeasuredHeight();
        oba obaVar = this.L;
        obaVar.g2 = M;
        obaVar.f2.G();
    }
}
