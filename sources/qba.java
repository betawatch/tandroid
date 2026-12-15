// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qba extends zba {
    public final /* synthetic */ rba L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qba(rba rbaVar, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.L = rbaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = bm.M(78.0f) + getMeasuredHeight();
        rba rbaVar = this.L;
        rbaVar.g2 = M;
        rbaVar.f2.G();
    }
}
